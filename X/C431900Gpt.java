package X;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.postprocessors.IterativeBoxBlurPostProcessor;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.face2face.game.Face2FaceEffectGameActivity;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gpt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431900Gpt extends Fragment implements SceneInterface {
    public static final /* synthetic */ int f = 0;
    public Effect d;
    public Map<Integer, View> c = new LinkedHashMap();
    public final C431890Gps e = new IEffectDownloadProgressListener() { // from class: X.0Gps
        @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
        public final void onSuccess(Effect effect) {
            Face2FaceEffectGameActivity face2FaceEffectGameActivity;
            FragmentActivity activity = this.LIZ.getActivity();
            if ((activity instanceof Face2FaceEffectGameActivity) && (face2FaceEffectGameActivity = (Face2FaceEffectGameActivity) activity) != null) {
                face2FaceEffectGameActivity.X3();
            }
        }

        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
        public final void onStart(Effect effect) throws Resources.NotFoundException {
            String string;
            Resources resources;
            ProgressBar progressBar = (ProgressBar) this.LIZ._$_findCachedViewById(R.id.jsq);
            if (progressBar != null) {
                progressBar.setProgress(0);
            }
            TextView textView = (TextView) this.LIZ._$_findCachedViewById(R.id.jsr);
            if (textView != null) {
                Context context = this.LIZ.getContext();
                if (context != null && (resources = context.getResources()) != null) {
                    string = resources.getString(R.string.__res_0x7f1133cf, "0%");
                } else {
                    string = null;
                }
                textView.setText(string);
            }
        }

        @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
        public final void onFail(Effect effect, ExceptionResult e) {
            String string;
            Intrinsics.checkNotNullParameter(e, "e");
            FragmentActivity activity = this.LIZ.getActivity();
            if (activity != null) {
                activity.finish();
            }
            Context context = this.LIZ.getContext();
            Context context2 = this.LIZ.getContext();
            if (context2 != null) {
                string = context2.getString(R.string.__res_0x7f11338e);
            } else {
                string = null;
            }
            DmtToast.makeNeutralToast(context, string).show();
        }

        @Override // com.ss.android.ugc.effectmanager.effect.listener.IEffectDownloadProgressListener
        public final void onProgress(Effect effect, int i, long j) throws Resources.NotFoundException {
            String string;
            Resources resources;
            ProgressBar progressBar = (ProgressBar) this.LIZ._$_findCachedViewById(R.id.jsq);
            if (progressBar != null) {
                progressBar.setProgress(i);
            }
            TextView textView = (TextView) this.LIZ._$_findCachedViewById(R.id.jsr);
            if (textView != null) {
                Context context = this.LIZ.getContext();
                if (context != null && (resources = context.getResources()) != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i);
                    sb.append('%');
                    string = resources.getString(R.string.__res_0x7f1133cf, StringBuilderCache.release(sb));
                } else {
                    string = null;
                }
                textView.setText(string);
            }
        }
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/face2face/game/GameLoadingFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "GameLoadingFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        String effect_id;
        List list;
        Effect effect = this.d;
        if (effect == null || (effect_id = effect.getEffect_id()) == null) {
            effect_id = "";
        }
        C431890Gps listener = this.e;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Map<String, List<IEffectDownloadProgressListener>> map = C0G3M.LIZIZ;
        if (map.containsKey(effect_id) && (list = (List) ((LinkedHashMap) map).get(effect_id)) != null) {
            list.remove(listener);
        }
        super.onDestroy();
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Effect effect;
        String uri;
        Face2FaceEffectGameActivity face2FaceEffectGameActivity;
        UrlModel icon_url;
        UrlModel icon_url2;
        UrlModel icon_url3;
        List<String> url_list;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        List<String> url_list2 = null;
        if (arguments != null) {
            effect = (Effect) arguments.getParcelable("effect_key");
        } else {
            effect = null;
        }
        this.d = effect;
        if (effect != null && (icon_url3 = effect.getIcon_url()) != null && (url_list = icon_url3.getUrl_list()) != null && (!url_list.isEmpty()) && (str = (String) CollectionsKt___CollectionsKt.first((List) url_list)) != null) {
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            imageRequestBuilderNewBuilderWithSource.setPostprocessor(new IterativeBoxBlurPostProcessor(25));
            ((SimpleDraweeView) _$_findCachedViewById(R.id.fam)).setImageRequest(imageRequestBuilderNewBuilderWithSource.build());
        }
        Effect effect2 = this.d;
        if (effect2 != null && (icon_url2 = effect2.getIcon_url()) != null) {
            uri = icon_url2.getUri();
        } else {
            uri = null;
        }
        Effect effect3 = this.d;
        if (effect3 != null && (icon_url = effect3.getIcon_url()) != null) {
            url_list2 = icon_url.getUrl_list();
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(uri, url_list2));
        lightenImageRequestBuilderLoad.into((ISmartImageView) _$_findCachedViewById(R.id.cover));
        lightenImageRequestBuilderLoad.display();
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C0GCY c0gcyLIZ = C0K58.LIZ(activity, activity);
            Effect effect4 = this.d;
            if (effect4 != null) {
                c0gcyLIZ.getClass();
                C0GU1 c0gu1 = c0gcyLIZ.a;
                if (c0gu1 != null && c0gu1.LJIJJ(effect4)) {
                    FragmentActivity activity2 = getActivity();
                    if ((activity2 instanceof Face2FaceEffectGameActivity) && (face2FaceEffectGameActivity = (Face2FaceEffectGameActivity) activity2) != null) {
                        face2FaceEffectGameActivity.X3();
                    }
                } else {
                    C431890Gps listener = this.e;
                    Intrinsics.checkNotNullParameter(listener, "listener");
                    String effectId = effect4.getEffect_id();
                    Intrinsics.checkNotNullParameter(effectId, "effectId");
                    Map<String, List<IEffectDownloadProgressListener>> map = C0G3M.LIZIZ;
                    if (map.containsKey(effectId)) {
                        List list = (List) ((LinkedHashMap) map).get(effectId);
                        if (list != null) {
                            list.add(listener);
                        }
                    } else {
                        map.put(effectId, CollectionsKt__CollectionsKt.mutableListOf(listener));
                    }
                    C0GU1 c0gu12 = c0gcyLIZ.a;
                    if (c0gu12 != null) {
                        c0gu12.fetchEffect(effect4, C0G3M.LIZ);
                    }
                }
            }
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.close);
        if (view_$_findCachedViewById != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view_$_findCachedViewById, new ALambdaS893S0100000_9(this, 168));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12fa, viewGroup, false);
    }
}
