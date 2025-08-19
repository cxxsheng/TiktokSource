package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.ss.android.download.api.ITTDownloader;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.comment.depend.AdCommentDependImpl;
import com.ss.android.ugc.aweme.ad.download.api.IAdAppDownloadService;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.197L, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C197L implements InterfaceC1044390dAw, Observer, DownloadStatusChangeListener, ByteXGenericLifecycleObserver {
    public final Fragment a;
    public final Aweme b;
    public final ViewGroup c;
    public InterfaceC215114190j d;
    public InterfaceC877700YOn e;
    public boolean f;
    public VideoCommentPageParam g;
    public Function0<Unit> h;
    public boolean i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f4493m;

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadStart(DownloadModel downloadModel, DownloadController downloadController) {
        Intrinsics.checkNotNullParameter(downloadModel, "downloadModel");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onPause() {
        LJII();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        LIZIZ();
    }

    public final IAdAppDownloadService LIZJ() {
        return (IAdAppDownloadService) this.k.getValue();
    }

    public final void LJII() {
        String downloadUrl;
        Aweme aweme = this.b;
        if (aweme != null && AwemeRawAdExtensions.LJII(aweme) && AwemeRawAdExtensions.LIZIZ(this.b) != null && this.f) {
            ITTDownloader iTTDownloaderLJIIJ = LIZJ().LJIIJ();
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b);
            if (awemeRawAdLIZIZ != null) {
                downloadUrl = awemeRawAdLIZIZ.getDownloadUrl();
            } else {
                downloadUrl = null;
            }
            iTTDownloaderLJIIJ.unbind(downloadUrl, hashCode());
            this.f = false;
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onIdle() {
        CharSequence text;
        Resources resources;
        Context context = this.a.getContext();
        if (context == null || (resources = context.getResources()) == null || (text = resources.getText(R.string.__res_0x7f114ddf)) == null) {
            text = "";
        }
        C190G.LIZ(this.e, text.toString());
    }

    public final void LIZIZ() {
        PkgInfos pkgInfos;
        Aweme aweme = this.b;
        if (aweme == null || !AwemeRawAdExtensions.LJII(aweme) || C193I.LJIILIIL(AwemeRawAdExtensions.LIZIZ(this.b), LJI(AwemeRawAdExtensions.LIZIZ(this.b)))) {
            return;
        }
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b);
        if ((awemeRawAdLIZIZ != null && (pkgInfos = awemeRawAdLIZIZ.getPkgInfos()) != null && pkgInfos.getJumpWeb()) || this.f) {
            return;
        }
        ITTDownloader iTTDownloaderLJIIJ = LIZJ().LJIIJ();
        Context context = this.a.getContext();
        int iHashCode = hashCode();
        AdDownloadModel adDownloadModelCreateDownloadModel = LIZJ().getDownloadDepend().createDownloadModel(this.a.getContext(), AwemeRawAdExtensions.LIZIZ(this.b));
        if (adDownloadModelCreateDownloadModel != null) {
            adDownloadModelCreateDownloadModel.setSdkMonitorScene("ad_comment_ad_widget");
        } else {
            adDownloadModelCreateDownloadModel = null;
        }
        iTTDownloaderLJIIJ.bind(context, iHashCode, this, adDownloadModelCreateDownloadModel);
        this.f = true;
    }

    @Override // X.InterfaceC1044390dAw
    public final void LIZ(C1318760kJT c1318760kJT) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.c);
        this.a.getLifecycle().removeObserver(this);
        if (c1318760kJT != null) {
            c1318760kJT.dl1(this);
        }
    }

    public final boolean LJI(AwemeRawAd awemeRawAd) {
        Boolean boolValueOf;
        if (awemeRawAd == null || awemeRawAd.getPkgInfos() == null) {
            return false;
        }
        PkgInfos pkgInfos = awemeRawAd.getPkgInfos();
        if (pkgInfos != null) {
            boolValueOf = Boolean.valueOf(pkgInfos.getJumpWeb());
        } else {
            boolValueOf = null;
        }
        if (!C0G0D.LIZLLL(boolValueOf)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFailed(DownloadShortInfo downloadShortInfo) {
        CharSequence text;
        Resources resources;
        Context context = this.a.getContext();
        if (context == null || (resources = context.getResources()) == null || (text = resources.getText(R.string.__res_0x7f11733e)) == null) {
            text = "";
        }
        C190G.LIZ(this.e, text.toString());
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadFinished(DownloadShortInfo downloadShortInfo) {
        CharSequence text;
        Resources resources;
        Context context = this.a.getContext();
        if (context == null || (resources = context.getResources()) == null || (text = resources.getText(R.string.__res_0x7f11149b)) == null) {
            text = "";
        }
        C190G.LIZ(this.e, text.toString());
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onInstalled(DownloadShortInfo downloadShortInfo) {
        CharSequence text;
        Resources resources;
        Context context = this.a.getContext();
        if (context == null || (resources = context.getResources()) == null || (text = resources.getText(R.string.__res_0x7f114de1)) == null) {
            text = "";
        }
        C190G.LIZ(this.e, text.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject LIZLLL(boolean r7) {
        /*
            r6 = this;
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto L8b
            com.ss.android.ugc.aweme.feed.model.comment.AdConvertCommentModel r0 = r0.getAdConvertCommentModel()
            if (r0 == 0) goto L8b
            int r1 = r0.getType()
            r0 = 1
            if (r1 == r0) goto L8b
            r0 = 2
            if (r1 == r0) goto L88
            r0 = 3
            if (r1 != r0) goto L8b
            java.lang.String r1 = "product_tab"
        L27:
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r1)
            if (r0 == 0) goto L32
            java.lang.String r0 = "tab_name"
            r5.put(r0, r1)
        L32:
            if (r7 == 0) goto L42
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            if (r0 == 0) goto L3b
            X.C1078460e3t.LIZ(r5, r0)
        L3b:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            if (r0 == 0) goto L42
            X.C1078460e3t.LIZIZ(r5, r0)
        L42:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r6.b
            if (r0 == 0) goto L7e
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r0)
            if (r0 == 0) goto L7e
            com.ss.android.mannor_data.model.StyleTemplate r0 = r0.styleTemplate
            if (r0 == 0) goto L7e
            java.util.Map r1 = r0.getComponentDataMap()
            if (r1 == 0) goto L7e
            java.lang.String r0 = "1270"
            java.lang.Object r0 = r1.get(r0)
            com.ss.android.mannor_data.model.ComponentData r0 = (com.ss.android.mannor_data.model.ComponentData) r0
            if (r0 == 0) goto L7e
            long r2 = r0.getId()
            java.lang.String r0 = "component_id"
            r5.put(r0, r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "commentArea component_id = "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "Spider_Mannor_SDK_Info"
            com.ss.android.ugc.aweme.ad.base.log.AdALogHelper.LJIIIIZZ(r0, r1)
        L7e:
            java.lang.String r1 = "ad_extra_data"
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r5)
            r4.put(r1, r0)
            return r4
        L88:
            java.lang.String r1 = "app_tab"
            goto L27
        L8b:
            java.lang.String r1 = "service_tab"
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C197L.LIZLLL(boolean):org.json.JSONObject");
    }

    public final void LJ(int i) {
        Boolean boolValueOf;
        Aweme aweme;
        String str;
        User author;
        Aweme aweme2 = this.b;
        String eventType = null;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            boolValueOf = Boolean.valueOf(author.isLive());
        } else {
            boolValueOf = null;
        }
        if (C0G0D.LIZLLL(boolValueOf)) {
            AdCommentDependImpl adCommentDependImpl = C1066270dkE.LIZ;
            Aweme aweme3 = this.b;
            VideoCommentPageParam videoCommentPageParam = this.g;
            if (videoCommentPageParam != null) {
                eventType = videoCommentPageParam.getEventType();
            }
            adCommentDependImpl.getClass();
            AdCommentDependImpl.LJIILIIL().getClass();
            AbstractC1566370qkq.LJJIII(aweme3, eventType);
        }
        Context context = this.a.getContext();
        if (context == null || (aweme = this.b) == null) {
            return;
        }
        AdCommentDependImpl adCommentDependImpl2 = C1066270dkE.LIZ;
        C21615119bm c21615119bm = (C21615119bm) this.j.getValue();
        String strCreateJumpSourceBtmToken = "";
        if (i != 5) {
            if (i != 6) {
                if (i != 36) {
                    if (i != 71) {
                        str = "";
                    } else {
                        str = "c710722.d30276";
                    }
                } else {
                    str = "c710722.d656637";
                }
            } else {
                str = "c710722.d17819";
            }
        } else {
            str = "c710722.d027602";
        }
        if (str.length() != 0) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via((View) this.c);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(str, pageFinderVia, null);
        }
        InterfaceC1564960qiZ interfaceC1564960qiZ = (InterfaceC1564960qiZ) this.f4493m.getValue();
        adCommentDependImpl2.getClass();
        AdCommentDependImpl.LJIILLIIL(context, aweme, c21615119bm, i, strCreateJumpSourceBtmToken, interfaceC1564960qiZ);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        VideoCommentPageParam videoCommentPageParam;
        InterfaceC877700YOn interfaceC877700YOn;
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null) {
            String str = c09bc.LIZ;
            int iHashCode = str.hashCode();
            Object obj2 = null;
            if (iHashCode != -1783102130) {
                if (iHashCode == 888988459 && str.equals("mannor_comment_ad_view_state")) {
                    Object obj3 = c09bc.LIZIZ;
                    if (obj3 == null) {
                        obj3 = Boolean.FALSE;
                    }
                    if (Intrinsics.areEqual(obj3, (Object) 0)) {
                        InterfaceC877700YOn interfaceC877700YOn2 = this.e;
                        if (interfaceC877700YOn2 != null) {
                            interfaceC877700YOn2.sendEvent("mannor.onViewReset", null);
                            return;
                        }
                        return;
                    }
                    if (Intrinsics.areEqual(obj3, (Object) 1)) {
                        if (!this.i) {
                            return;
                        }
                        JSONObject jSONObjectLIZLLL = LIZLLL(false);
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.b);
                        C1033110csk c1033110csk = new C1033110csk();
                        c1033110csk.LIZ = awemeRawAdLIZIZ;
                        c1033110csk.LIZLLL = jSONObjectLIZLLL;
                        C197M.LJIIJJI(awemeRawAdLIZIZ, "comment_end_show", c1033110csk.LIZ());
                        InterfaceC877700YOn interfaceC877700YOn3 = this.e;
                        if (interfaceC877700YOn3 == null) {
                            return;
                        }
                        interfaceC877700YOn3.sendEvent("mannor.onViewShow", null);
                        return;
                    }
                    if (!Intrinsics.areEqual(obj3, (Object) 2) || (interfaceC877700YOn = this.e) == null) {
                        return;
                    }
                    interfaceC877700YOn.sendEvent("mannor.onViewHide", null);
                    return;
                }
                return;
            }
            if (!str.equals("mannor_comment_aweme_and_params")) {
                return;
            }
            this.i = true;
            InterfaceC877700YOn interfaceC877700YOn4 = this.e;
            if (interfaceC877700YOn4 != null) {
                interfaceC877700YOn4.sendEvent("mannor.onViewReset", null);
            }
            Object obj4 = c09bc.LIZIZ;
            if (obj4 != null) {
                obj2 = obj4;
            }
            Pair pair = (Pair) obj2;
            if (pair == null || (videoCommentPageParam = (VideoCommentPageParam) pair.getSecond()) == null) {
                return;
            }
            this.g = videoCommentPageParam;
            ((C21615119bm) this.j.getValue()).LIZJ(this.a.getContext(), this.b);
            LJII();
            LIZIZ();
        }
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadActive(DownloadShortInfo downloadShortInfo, int i) {
        CharSequence text;
        Resources resources;
        Context context = this.a.getContext();
        if (context == null || (resources = context.getResources()) == null || (text = resources.getText(R.string.__res_0x7f1105d0)) == null) {
            text = "";
        }
        C190G.LIZ(this.e, text.toString());
    }

    @Override // com.ss.android.download.api.download.DownloadStatusChangeListener
    public final void onDownloadPaused(DownloadShortInfo downloadShortInfo, int i) {
        CharSequence text;
        Resources resources;
        Context context = this.a.getContext();
        if (context == null || (resources = context.getResources()) == null || (text = resources.getText(R.string.__res_0x7f111f0a)) == null) {
            text = "";
        }
        C190G.LIZ(this.e, text.toString());
    }

    public C197L(ViewGroup rootView, Fragment fragment, Aweme aweme) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = fragment;
        this.b = aweme;
        this.c = rootView;
        this.i = true;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS342S0000000_44.get$arr$(148));
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS337S0000000_39.get$arr$(333));
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS870S0100000_39(this, 451));
        this.f4493m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS870S0100000_39(this, 450));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(X.C1318760kJT r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 447
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C197L.LJFF(X.0kJT, kotlin.jvm.functions.Function0, java.lang.String):void");
    }
}
