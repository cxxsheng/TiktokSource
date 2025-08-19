package X;

import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.util.Size;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.ui.UIScene;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentTransition;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.selectframe.InfiniSelectFrameEditParams;
import com.ss.android.ugc.aweme.selectframe.InfiniSelectFrameEnterMethod;
import com.ss.android.ugc.aweme.shortvideo.selectframe.SelectFrameEditData;
import com.ss.android.ugc.aweme.tools.infini.selectframe.tracker.view.FrameHorizontalScrollView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.editor.track.frame.RefreshFrom;
import com.ss.ugc.android.editor.track.frame.VideoFrameCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* renamed from: X.0Tza, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769150Tza extends UIScene<C766740Tvh, C1256604p7> implements InterfaceC680210QfQ {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final C680150QfK b;
    public FrameHorizontalScrollView c;
    public View d;
    public final C680150QfK e;
    public final C680150QfK f;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.AbstractC2201941Azt, com.bytedance.scene.Scene
    public final void onDestroyView() {
        VideoFrameCache videoFrameCache;
        super.onDestroyView();
        FrameHorizontalScrollView frameHorizontalScrollView = this.c;
        if (frameHorizontalScrollView != null && (videoFrameCache = frameHorizontalScrollView.c) != null) {
            videoFrameCache.LJIIIIZZ(frameHorizontalScrollView.g);
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C769150Tza.class, "selectFrameEditData", "getSelectFrameEditData()Lcom/ss/android/ugc/aweme/shortvideo/selectframe/SelectFrameEditData;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C769150Tza.class, "selectFramePreviewComponentApi", "getSelectFramePreviewComponentApi()Lcom/ss/android/ugc/aweme/tools/infini/selectframe/preview/SelectFramePreviewComponentApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(C769150Tza.class, "params", "getParams()Lcom/ss/android/ugc/aweme/selectframe/InfiniSelectFrameEditParams;", 0);
        Reflection.property1(propertyReference1Impl3);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public final int LLJJIJIIJIL() {
        C680150QfK c680150QfK = this.b;
        KProperty<?>[] kPropertyArr = g;
        if (((SelectFrameEditData) c680150QfK.getValue(this, kPropertyArr[0])).getVideoWidth() / ((SelectFrameEditData) this.b.getValue(this, kPropertyArr[0])).getVideoWidth() > 1.7777778f) {
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 42, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public C769150Tza(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, SelectFrameEditData.class);
        this.e = C680170QfM.LIZ(diContainer, InterfaceC766750Tvi.class);
        this.f = C680170QfM.LIZ(diContainer, InfiniSelectFrameEditParams.class);
    }

    @Override // com.bytedance.scene.Scene
    public final void onViewCreated(View view, Bundle bundle) {
        Boolean boolValueOf;
        long jLIZLLL;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        final FrameHorizontalScrollView frameHorizontalScrollView = (FrameHorizontalScrollView) findViewById(R.id.xor);
        if (frameHorizontalScrollView != null) {
            List<NLETrackSlot> slots = ((InterfaceC766750Tvi) this.e.getValue(this, g[1])).RU0();
            int iLLJJIJIIJIL = LLJJIJIIJIL();
            Intrinsics.checkNotNullParameter(slots, "slots");
            C0LYM c0lym = frameHorizontalScrollView.g;
            c0lym.getClass();
            c0lym.d = slots;
            if (frameHorizontalScrollView.b == null) {
                C769210Tzg c769210Tzg = new C769210Tzg(frameHorizontalScrollView.getContext());
                c769210Tzg.setFrameFetcher(frameHorizontalScrollView.f);
                frameHorizontalScrollView.k.addView(c769210Tzg, 0, new FrameLayout.LayoutParams(-2, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                frameHorizontalScrollView.b = c769210Tzg;
            }
            C769210Tzg c769210Tzg2 = frameHorizontalScrollView.b;
            if (c769210Tzg2 != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(slots, 10));
                Iterator<T> it = slots.iterator();
                while (true) {
                    if (it.hasNext()) {
                        NLETrackSlot nLETrackSlot = (NLETrackSlot) it.next();
                        NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                        if (nLESegmentVideoDynamicCast == null) {
                            break;
                        }
                        NLESegmentTransition nLESegmentTransitionLJJJLL = nLETrackSlot.LJJJLL();
                        if (nLESegmentTransitionLJJJLL != null) {
                            boolValueOf = Boolean.valueOf(nLESegmentTransitionLJJJLL.LIZJ());
                        } else {
                            boolValueOf = null;
                        }
                        if (C759160TjT.LIZLLL(boolValueOf)) {
                            jLIZLLL = nLETrackSlot.LJJJLL().LIZLLL();
                        } else {
                            jLIZLLL = 0;
                        }
                        NLESegmentVideo.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
                        arrayList.add(new C769190Tze(nLESegmentVideoDynamicCast, nLESegmentVideoDynamicCast.getTimeClipStart(), nLESegmentVideoDynamicCast.getDuration(), C548350LVu.LIZJ(nLETrackSlot), C721520SBv.LIZ(nLESegmentVideoDynamicCast), C548350LVu.LIZIZ(C548350LVu.LIZJ(nLETrackSlot)), jLIZLLL, nLETrackSlot.LJIIJJI(), nLETrackSlot.LIZIZ()));
                    } else {
                        c769210Tzg2.a = arrayList;
                        Iterator it2 = arrayList.iterator();
                        long j = 0;
                        while (it2.hasNext()) {
                            C769190Tze c769190Tze = (C769190Tze) it2.next();
                            j += c769190Tze.LIZJ - c769190Tze.LJI;
                        }
                        c769210Tzg2.e = j / 1000;
                        c769210Tzg2.k = (int) Math.rint(r7 / c769210Tzg2.b);
                        float screenWidth = UIUtils.getScreenWidth(c769210Tzg2.getContext()) / c769210Tzg2.e;
                        c769210Tzg2.d = screenWidth;
                        c769210Tzg2.b = iLLJJIJIIJIL * screenWidth;
                        c769210Tzg2.c = iLLJJIJIIJIL;
                        c769210Tzg2.requestLayout();
                        c769210Tzg2.invalidate();
                    }
                }
            }
            VideoFrameCache videoFrameCache = new VideoFrameCache(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new Size(iLLJJIJIIJIL, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
            videoFrameCache.LIZIZ(frameHorizontalScrollView.g);
            videoFrameCache.LJI(false, RefreshFrom.UNKNOWN);
            frameHorizontalScrollView.c = videoFrameCache;
            frameHorizontalScrollView.setFrameScrollListener(new C0MC1() { // from class: X.0Tzc
                @Override // X.C0MC1
                public final void LIZIZ() {
                }

                @Override // X.C0MC1
                public final void LIZ(boolean z) {
                    this.LIZ.getUiActions().LIZJ.invoke(Long.valueOf(frameHorizontalScrollView.getCurTimePosition()), Boolean.valueOf(z));
                }
            });
        } else {
            frameHorizontalScrollView = null;
        }
        this.c = frameHorizontalScrollView;
        View viewFindViewById = findViewById(R.id.xom);
        if (viewFindViewById != null) {
            ViewGroup.LayoutParams layoutParams = viewFindViewById.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = LLJJIJIIJIL() + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewFindViewById, layoutParams);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        } else {
            viewFindViewById = null;
        }
        this.d = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.xol);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 4281));
        }
        View viewFindViewById3 = findViewById(R.id.xoo);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 4282));
        }
        TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0Tzb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float pxPerMs;
                C769150Tza c769150Tza = this.a;
                FrameHorizontalScrollView frameHorizontalScrollView2 = c769150Tza.c;
                if (frameHorizontalScrollView2 != null) {
                    long selectedFrameInVideo = ((SelectFrameEditData) c769150Tza.b.getValue(c769150Tza, C769150Tza.g[0])).getSelectedFrameInVideo();
                    if (!frameHorizontalScrollView2.h) {
                        float f = selectedFrameInVideo;
                        C769210Tzg c769210Tzg3 = frameHorizontalScrollView2.b;
                        if (c769210Tzg3 != null) {
                            pxPerMs = c769210Tzg3.getPxPerMs();
                        } else {
                            pxPerMs = 0.0f;
                        }
                        int i = (int) (f * pxPerMs);
                        if (frameHorizontalScrollView2.getScrollX() != i) {
                            frameHorizontalScrollView2.scrollTo(i, 0);
                        }
                    }
                }
            }
        });
        TextView textView = (TextView) findViewById(R.id.xon);
        if (textView != null && ((InfiniSelectFrameEditParams) this.f.getValue(this, g[2])).e == InfiniSelectFrameEnterMethod.ADD_FRAME) {
            textView.setText(textView.getContext().getText(R.string.__res_0x7f117a7a));
        }
    }

    @Override // X.AbstractC2201941Azt, X.AbstractC2274651Dts, com.bytedance.scene.Scene
    public final ViewGroup onCreateView(LayoutInflater inflater, ViewGroup container, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(container, "container");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2e9d, container, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        return (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
