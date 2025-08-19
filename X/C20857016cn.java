package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.videoanalyzeentrance.VideoAnalyzePopupData;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16cn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20857016cn extends AbsFragment {
    public static final /* synthetic */ int f = 0;
    public VideoAnalyzePopupData c;
    public BulletContainerView d;
    public final C20857216cp e = new IBulletLifeCycle.Base() { // from class: X.16cp
    };

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/videoanalyzeentrance/VideoAnalyzeLynxFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VideoAnalyzeLynxFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        BulletContainerView bulletContainerView = this.d;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        BulletContainerView bulletContainerView = this.d;
        if (bulletContainerView != null) {
            bulletContainerView.onEnterBackground();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        BulletContainerView bulletContainerView = this.d;
        if (bulletContainerView != null) {
            bulletContainerView.onEnterForeground();
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (z) {
            BulletContainerView bulletContainerView = this.d;
            if (bulletContainerView != null) {
                bulletContainerView.onEnterForeground();
                return;
            }
            return;
        }
        BulletContainerView bulletContainerView2 = this.d;
        if (bulletContainerView2 == null) {
            return;
        }
        bulletContainerView2.onEnterBackground();
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Serializable serializable;
        VideoAnalyzePopupData videoAnalyzePopupData;
        String strRelease;
        String from;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.d = (BulletContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fzn);
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("popup_data");
        } else {
            serializable = null;
        }
        if (serializable instanceof VideoAnalyzePopupData) {
            videoAnalyzePopupData = (VideoAnalyzePopupData) serializable;
        } else {
            videoAnalyzePopupData = null;
        }
        this.c = videoAnalyzePopupData;
        if (videoAnalyzePopupData == null || (strRelease = videoAnalyzePopupData.getSchema()) == null) {
            strRelease = "aweme://lynxview/?url=https%3A%2F%2Flf-dy-gr-sourcecdn.bytegecko.com%2Fobj%2Fbyte-gurd-source-gr%2Fdouyin_creator%2Flynx_h5%2Fresource%2Fcreator_lynx_h5%2Fdouyin-item-analysis-popup-new%2Ftemplate.js&hide_nav_bar=1&should_full_screen=1&enable_canvas=1&enable_canvas_optimize=1&container_bg_color=00000000&enable_prefetch=1&diagnose_type=1";
        }
        BulletContainerView bulletContainerView = this.d;
        if (bulletContainerView != null) {
            Context context = bulletContainerView.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            bulletContainerView.setActivityWrapper(new C1541590q6s((Activity) context));
            VideoAnalyzePopupData videoAnalyzePopupData2 = this.c;
            if (videoAnalyzePopupData2 != null) {
                from = videoAnalyzePopupData2.getFrom();
            } else {
                from = null;
            }
            if (Intrinsics.areEqual(from, "from_only_diagnose")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append("&need_hide_top_margin=1");
                strRelease = StringBuilderCache.release(sb);
            }
            Uri uri = Uri.parse(strRelease);
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            contextProviderFactory.registerHolder(InterfaceC373400Edj.class, new InterfaceC373400Edj() { // from class: X.16co
                @Override // X.InterfaceC373400Edj
                public final Map<String, Object> OD() {
                    Integer diagnoseType;
                    VideoAnalyzePopupData videoAnalyzePopupData3;
                    Integer popupType;
                    String str;
                    String bizLogExtra;
                    String bizData;
                    C20857016cn c20857016cn = this.a;
                    c20857016cn.getClass();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    VideoAnalyzePopupData videoAnalyzePopupData4 = c20857016cn.c;
                    if (videoAnalyzePopupData4 != null && (bizData = videoAnalyzePopupData4.getBizData()) != null) {
                        linkedHashMap.put("biz_data", bizData);
                    }
                    VideoAnalyzePopupData videoAnalyzePopupData5 = c20857016cn.c;
                    if (videoAnalyzePopupData5 != null && (bizLogExtra = videoAnalyzePopupData5.getBizLogExtra()) != null) {
                        linkedHashMap.put("biz_log_extra", bizLogExtra);
                    }
                    VideoAnalyzePopupData videoAnalyzePopupData6 = c20857016cn.c;
                    if (videoAnalyzePopupData6 != null && (diagnoseType = videoAnalyzePopupData6.getDiagnoseType()) != null && diagnoseType.intValue() == 11 && (videoAnalyzePopupData3 = c20857016cn.c) != null && (popupType = videoAnalyzePopupData3.getPopupType()) != null) {
                        if (popupType.intValue() > 0) {
                            str = "personal_homepage_covertag";
                        } else {
                            str = "personal_homepage";
                        }
                        linkedHashMap.put("enter_from", str);
                    }
                    return linkedHashMap;
                }
            });
            Intrinsics.checkNotNull(uri);
            bulletContainerView.loadUri(uri, null, contextProviderFactory, this.e);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0b59, viewGroup, false);
    }
}
