package X;

import Y.ACListenerS43S0100000_6;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.DataCenterMiddlewareExKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.voicechat.subtitle.LinkmicSubtitleUIWidget$initDataContext$pair$1;
import com.bytedance.android.live.liveinteract.voicechat.subtitle.SubtitleRecyclerView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicUILayout;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleSettingStatus;
import com.bytedance.android.livesdk.chatroom.model.interact.LinkmicSubtitleStyle;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.interactivity.api.DragContainer;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0Q9B, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0Q9B extends MiddlewareRoomWidget implements InterfaceC672040QHn, C0Q9M, C06WO {
    public static final int r = UtilityKotlinExtentionsKt.LJIIJ(114);
    public static final int s = UtilityKotlinExtentionsKt.LJIIJ(400);

    /* renamed from: t, reason: collision with root package name */
    public static final int f2009t = UtilityKotlinExtentionsKt.LJIIJ(52);
    public static final int u = UtilityKotlinExtentionsKt.LJIIJ(59);
    public static final int v = UtilityKotlinExtentionsKt.LJIIJ(12);
    public static final int w;
    public static final int x;
    public DragContainer a;
    public View b;
    public View c;
    public View d;
    public InterfaceC669880Q9f e;
    public ViewGroup f;
    public ViewGroup g;
    public SubtitleRecyclerView h;
    public TextView i;
    public C0Q9F j;
    public final CompositeDisposable k = new CompositeDisposable();
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f2010m;
    public int n;
    public boolean o;
    public HybridCard p;
    public int q;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0Q9M
    public final HybridCard M1() {
        return this.p;
    }

    public final boolean isAnchor() {
        return DataCenterMiddlewareExKt.isMiddlewareAnchor(this.dataCenter, false);
    }

    public final int Kg() {
        if (C0Q99.LIZ(getRoom())) {
            return u;
        }
        return f2009t;
    }

    @Override // X.C0Q9M
    public final boolean e9() {
        DragContainer dragContainer = this.a;
        if (dragContainer == null || dragContainer.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    public final IRoom getRoom() {
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        return DataCenterMiddlewareExKt.middlewareRoom(dataCenter);
    }

    public C0Q9B() {
        int i = r;
        this.l = i;
        int iLJIL = C1621630sBy.LJIL() - i;
        int i2 = s;
        this.f2010m = iLJIL - i2;
        this.n = i2;
    }

    @Override // X.C0Q9M
    public final void H0() {
        C0Q9F c0q9f = this.j;
        if (c0q9f != null) {
            TextView textView = c0q9f.LIZJ;
            if (textView != null) {
                textView.setText("");
            }
            C0Q9H c0q9h = c0q9f.LJ;
            if (c0q9h != null) {
                c0q9h.b.clear();
            }
            C0Q9H c0q9h2 = c0q9f.LJ;
            if (c0q9h2 != null) {
                c0q9h2.notifyDataSetChanged();
            }
        }
    }

    @Override // X.C06WO
    public final boolean Ka() {
        C0Q9C.e.getClass();
        C0C6O c0c6oLIZJ = C0Q9D.LIZJ();
        if (c0c6oLIZJ != null && !c0c6oLIZJ.isRecording()) {
            return true;
        }
        return false;
    }

    @Override // X.C0Q9M
    public final int Sb() {
        View view;
        int height;
        Object obj = this.e;
        if (!(obj instanceof FrameLayout) || (view = (View) obj) == null || (height = view.getHeight()) == 0) {
            return C1621630sBy.LJIL();
        }
        return height;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        DragContainer dragContainer = this.a;
        if (dragContainer != null) {
            UtilityKotlinExtentionsKt.LJIJI(dragContainer);
        }
        C0Q9F c0q9f = this.j;
        if (c0q9f != null) {
            c0q9f.LIZ();
        }
        this.k.clear();
    }

    static {
        UtilityKotlinExtentionsKt.LJIIJ(6);
        w = UtilityKotlinExtentionsKt.LJIIJ(222);
        x = UtilityKotlinExtentionsKt.LJIIJ(120);
    }

    public final Pair<Float, Float> Jg() {
        return TuplesKt.to(Float.valueOf(v / C1621630sBy.LJJI()), Float.valueOf((this.f2010m - Kg()) / this.f2010m));
    }

    @Override // X.InterfaceC672040QHn
    public final void LIZ() {
        RxBus.LIZJ().LIZ(new C060O(true));
        C0Q9I c0q9i = C0Q9A.LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TalkRoomLogUtils.LJLIIL(Integer.valueOf(TalkRoomLogUtils.LJIILL()), null, linkedHashMap);
        C0Q9A.LJIIIIZZ(linkedHashMap);
        MiddlewareLiveLogger.inst().sendLog("livesdk_audience_voiceroom_caption_move", linkedHashMap, IRoom.class);
    }

    public final Pair<Float, Float> Lg() {
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(90);
        int iLJIIJ2 = UtilityKotlinExtentionsKt.LJIIJ(90);
        return TuplesKt.to(Float.valueOf((((C1621630sBy.LJJI() - iLJIIJ) / 2) + iLJIIJ) / C1621630sBy.LJJI()), Float.valueOf(((iLJIIJ2 - Kg()) / 2) / this.f2010m));
    }

    @Override // X.C0Q9M
    public final void Q3() {
        DragContainer dragContainer = this.a;
        if (dragContainer != null && dragContainer.getVisibility() == 8) {
            return;
        }
        DragContainer dragContainer2 = this.a;
        if (dragContainer2 != null) {
            UtilityKotlinExtentionsKt.LJIJI(dragContainer2);
        }
        if (C0Q6X.LIZIZ().getSubtitlePatchLynxEnable()) {
            HybridCard hybridCard = this.p;
            if (hybridCard != null) {
                hybridCard.release();
            }
            ViewGroup viewGroup = this.g;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.p);
            }
            this.p = null;
            return;
        }
        C0Q9F c0q9f = this.j;
        if (c0q9f == null) {
            return;
        }
        c0q9f.LIZ();
    }

    @Override // X.C0Q9M
    public final float a7() {
        float translationX;
        int iLJJI;
        DragContainer dragContainer = this.a;
        if (dragContainer != null) {
            float translationX2 = dragContainer.getTranslationX();
            int i = w;
            float f = translationX2 + i;
            int iLJJI2 = C1621630sBy.LJJI();
            int i2 = v;
            if (f > iLJJI2 - i2) {
                translationX = (C1621630sBy.LJJI() - i2) - i;
            } else {
                translationX = dragContainer.getTranslationX();
            }
            iLJJI = C1621630sBy.LJJI();
        } else {
            translationX = v;
            iLJJI = C1621630sBy.LJJI();
        }
        return translationX / iLJJI;
    }

    @Override // X.C0Q9M
    public final void Rd() {
        int i;
        InterfaceC1162204Zt<LinkmicSubtitleSettingStatus> interfaceC1162204ZtZk1;
        LinkmicSubtitleSettingStatus value;
        DragContainer dragContainer = this.a;
        if (dragContainer != null && dragContainer.getVisibility() == 0) {
            return;
        }
        DragContainer dragContainer2 = this.a;
        if (dragContainer2 != null) {
            UtilityKotlinExtentionsKt.LJIL(dragContainer2);
        }
        if (C0Q6X.LIZIZ().getSubtitlePatchLynxEnable()) {
            if (this.p == null) {
                C0Q9C.e.getClass();
                C0Q9C c0q9cLIZ = C0Q9D.LIZ();
                if (c0q9cLIZ != null && (interfaceC1162204ZtZk1 = c0q9cLIZ.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null && value.getSubtitleStyle() == LinkmicSubtitleStyle.LONG.ordinal()) {
                    i = w;
                } else {
                    i = x;
                }
                this.q = i;
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                HybridCard hybridCardLJFF = C0Q99.LJFF(this.q, context);
                this.p = hybridCardLJFF;
                if (hybridCardLJFF != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridCardLJFF, new ConstraintLayout.LayoutParams(this.q, u));
                    ViewGroup viewGroup = this.g;
                    if (viewGroup != null) {
                        viewGroup.addView(hybridCardLJFF);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        C0Q9F c0q9f = this.j;
        if (c0q9f == null) {
            return;
        }
        QmiHandler.removeCallbacksAndMessages2(c0q9f.LJII, null);
        c0q9f.LJII.sendEmptyMessage(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() throws Throwable {
        C0Q9C c0q9cLIZ;
        InterfaceC1162204Zt<LinkmicSubtitleSettingStatus> interfaceC1162204ZtZk1;
        LinkmicSubtitleSettingStatus value;
        DataCenter dataCenter;
        ViewGroup viewGroup;
        IInteractService iInteractService;
        boolean z;
        ViewGroup viewGroup2;
        int i;
        DragContainer dragContainer;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        SubtitleRecyclerView subtitleRecyclerView;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        InterfaceC669880Q9f interfaceC669880Q9f;
        super.onCreate();
        Pair pairLIZ = C183P.LIZ(LinkmicSubtitleUIWidget$initDataContext$pair$1.INSTANCE);
        C0Q9J c0q9j = (C0Q9J) pairLIZ.getFirst();
        ((InterfaceC1702506eq) c0q9j.b.LIZ(c0q9j, C0Q9J.d[0])).LIZLLL(this);
        C183Q.LIZ(InterfaceC670020Q9t.class, c0q9j);
        this.k.add((Disposable) pairLIZ.getSecond());
        ViewGroup viewGroup5 = this.containerView;
        if (viewGroup5 != 0) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup5.getContext());
            if (C0Q99.LIZ(getRoom())) {
                i = R.layout.__res_0x7f0d3f05;
            } else {
                i = R.layout.__res_0x7f0d3f04;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i, viewGroup5, false);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof DragContainer) {
                dragContainer = (DragContainer) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            } else {
                dragContainer = null;
            }
            this.a = dragContainer;
            if (dragContainer != null) {
                viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(dragContainer, R.id.oxo);
            } else {
                viewGroup3 = null;
            }
            this.f = viewGroup3;
            DragContainer dragContainer2 = this.a;
            if (dragContainer2 != null) {
                viewGroup4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(dragContainer2, R.id.oxn);
            } else {
                viewGroup4 = null;
            }
            this.g = viewGroup4;
            DragContainer dragContainer3 = this.a;
            if (dragContainer3 != null) {
                subtitleRecyclerView = (SubtitleRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(dragContainer3, R.id.oxq);
            } else {
                subtitleRecyclerView = null;
            }
            this.h = subtitleRecyclerView;
            DragContainer dragContainer4 = this.a;
            if (dragContainer4 != null) {
                textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(dragContainer4, R.id.yrd);
            } else {
                textView = null;
            }
            this.i = textView;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup5.getContext()), R.layout.__res_0x7f0d3f03, viewGroup5, false);
            this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.fl3);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            View view = new View(viewGroup5.getContext());
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"));
            this.d = view;
            if (viewGroup5 instanceof InterfaceC669880Q9f) {
                interfaceC669880Q9f = (InterfaceC669880Q9f) viewGroup5;
            } else {
                interfaceC669880Q9f = null;
            }
            this.e = interfaceC669880Q9f;
            if ((isAnchor() && C0Q99.LIZ(getRoom())) || !isAnchor()) {
                View view2 = this.c;
                if (view2 != null) {
                    UtilityKotlinExtentionsKt.LJIJI(view2);
                }
                InterfaceC669880Q9f interfaceC669880Q9f2 = this.e;
                if (interfaceC669880Q9f2 != null) {
                    interfaceC669880Q9f2.setDisableDelete(true);
                }
            }
        }
        if (isAnchor() && C0Q99.LIZ(getRoom()) && (viewGroup2 = this.f) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new ACListenerS43S0100000_6(this, 193));
        }
        DragContainer dragContainer5 = this.a;
        if (dragContainer5 != null) {
            int iLIZJ = C0Q99.LIZJ(getRoom());
            if (iLIZJ != 0 && iLIZJ != 2 && iLIZJ != 3 && iLIZJ != 4) {
                z = false;
            } else {
                z = true;
            }
            dragContainer5.setEnableDrag(z);
        }
        if (C0Q6X.LIZIZ().getSubtitlePatchLynxEnable()) {
            ViewGroup viewGroup6 = this.g;
            if (viewGroup6 != null) {
                viewGroup6.setVisibility(0);
            }
            ViewGroup viewGroup7 = this.f;
            if (viewGroup7 != null) {
                viewGroup7.setVisibility(8);
            }
        } else {
            ViewGroup viewGroup8 = this.g;
            if (viewGroup8 != null) {
                viewGroup8.setVisibility(8);
            }
            ViewGroup viewGroup9 = this.f;
            if (viewGroup9 != null) {
                viewGroup9.setVisibility(0);
            }
        }
        ViewGroup viewGroup10 = this.containerView;
        if (viewGroup10 != null) {
            Context context = viewGroup10.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            this.j = new C0Q9F(context, getRoom(), this.h, this.i);
        }
        this.l = r;
        this.f2010m = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getAudioTalkSeatBottomPos(getRoom()) - this.l;
        this.n = (Sb() - this.l) - this.f2010m;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AudioSubtitle] initAreaHeight deleteAreaHeight=");
        sb.append(this.l);
        sb.append(", dragContainerHeight=");
        sb.append(this.f2010m);
        sb.append(", forbiddenAreaHeight=");
        sb.append(this.n);
        ALogger.i("LinkmicSubtitleUIWidget", StringBuilderCache.release(sb));
        if (((Boolean) C668970Q5s.g0.getValue(null, C668970Q5s.LIZ[291])).booleanValue() && this.n <= 0 && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && iInteractService.getCurUILayout() == 28) {
            this.n = UtilityKotlinExtentionsKt.LJIIJ(300);
            this.f2010m = (C1621630sBy.LJIL() - this.l) - this.n;
        }
        C0Q9S c0q9s = this.e;
        if (c0q9s != null) {
            View view3 = this.b;
            if (view3 != null) {
                c0q9s.LJFF(this.l, view3);
            }
            View view4 = this.d;
            if (view4 != null) {
                c0q9s.LIZLLL(this.n, view4);
            }
            int i2 = v;
            c0q9s.LJII(i2, 0, i2);
            Object obj = this.e;
            if ((obj instanceof ViewGroup) && (viewGroup = (ViewGroup) obj) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.a);
            }
            DragContainer dragContainer6 = this.a;
            if (dragContainer6 != null) {
                dragContainer6.setDragParentView(c0q9s);
                c0q9s.LIZ(dragContainer6);
            }
            th(i2, (Sb() - this.n) - Kg());
            c0q9s.setDragCallback(this);
        }
        if (((Boolean) C0Q6W.O2.getValue(null, C0Q6W.LIZ[428])).booleanValue() && (dataCenter = this.dataCenter) != null) {
            dataCenter.lambda$put$1("cmd_linkmic_subtitle_ui_widget_load", Boolean.TRUE);
        }
        if (C0Q99.LIZ(getRoom())) {
            C0Q9C.e.getClass();
            if (C0Q9D.LJ() && (c0q9cLIZ = C0Q9D.LIZ()) != null && (interfaceC1162204ZtZk1 = c0q9cLIZ.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null) {
                de(value.getSubtitleStyle());
                h2((float) value.getX(), (float) value.getY(), "init");
            }
        }
    }

    @Override // X.C0Q9M
    public final void Bg(List<C666310Py6> subtitleList) {
        C0Q9F c0q9f;
        Intrinsics.checkNotNullParameter(subtitleList, "subtitleList");
        DragContainer dragContainer = this.a;
        if ((dragContainer == null || dragContainer.getVisibility() != 8) && !((ArrayList) subtitleList).isEmpty() && (c0q9f = this.j) != null) {
            c0q9f.LIZJ(subtitleList);
        }
    }

    @Override // X.C0Q9M
    public final void de(int i) {
        int i2;
        if (i == LinkmicSubtitleStyle.LONG.ordinal()) {
            i2 = w;
        } else {
            i2 = x;
        }
        if (this.q == i2) {
            return;
        }
        this.q = i2;
        ViewGroup viewGroup = this.f;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0Q9E
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    FrameLayout.LayoutParams layoutParams;
                    FrameLayout.LayoutParams layoutParams2;
                    ViewGroup.LayoutParams layoutParams3 = null;
                    if (C0Q6X.LIZIZ().getSubtitlePatchLynxEnable()) {
                        ViewGroup viewGroup2 = this.a.g;
                        if (viewGroup2 != null) {
                            layoutParams3 = viewGroup2.getLayoutParams();
                        }
                        if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                            C0Q9B c0q9b = this.a;
                            layoutParams2.width = c0q9b.q;
                            ViewGroup viewGroup3 = c0q9b.g;
                            if (viewGroup3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, layoutParams2);
                            }
                        }
                        HybridCard hybridCard = this.a.p;
                        if (hybridCard != null) {
                            hybridCard.release();
                            C0Q9B c0q9b2 = this.a;
                            ViewGroup viewGroup4 = c0q9b2.g;
                            if (viewGroup4 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup4, c0q9b2.p);
                            }
                            C0Q9B c0q9b3 = this.a;
                            Context context = c0q9b3.context;
                            Intrinsics.checkNotNullExpressionValue(context, "context");
                            c0q9b3.p = C0Q99.LJFF(this.a.q, context);
                            C0Q9B c0q9b4 = this.a;
                            HybridCard hybridCard2 = c0q9b4.p;
                            if (hybridCard2 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridCard2, new ConstraintLayout.LayoutParams(c0q9b4.q, C0Q9B.u));
                                ViewGroup viewGroup5 = c0q9b4.g;
                                if (viewGroup5 != null) {
                                    viewGroup5.addView(hybridCard2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    ViewGroup viewGroup6 = this.a.f;
                    if (viewGroup6 != null) {
                        layoutParams3 = viewGroup6.getLayoutParams();
                    }
                    if (!(layoutParams3 instanceof FrameLayout.LayoutParams) || (layoutParams = (FrameLayout.LayoutParams) layoutParams3) == null) {
                        return;
                    }
                    C0Q9B c0q9b5 = this.a;
                    layoutParams.width = c0q9b5.q;
                    ViewGroup viewGroup7 = c0q9b5.f;
                    if (viewGroup7 == null) {
                        return;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup7, layoutParams);
                }
            });
        }
    }

    @Override // X.InterfaceC672040QHn
    public final void g6(boolean z) {
        float f;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        if (z) {
            f = 1.2f;
        } else {
            f = 1.0f;
        }
        View view = this.c;
        if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null) {
            viewPropertyAnimatorAnimate.scaleX(f).setDuration(200L).start();
            ViewPropertyAnimator duration = viewPropertyAnimatorAnimate.scaleY(f).setDuration(200L);
            if (duration != null) {
                duration.start();
            }
        }
    }

    @Override // X.C0Q9M
    public final Pair<Float, Float> P1(boolean z) {
        Pair<Float, Float> pairJg;
        if (z) {
            pairJg = Lg();
        } else {
            pairJg = Jg();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AudioSubtitle] subtitleInitPosition dragContainerHeight=");
        sb.append(this.f2010m);
        sb.append(", x=");
        sb.append(pairJg.getFirst().floatValue());
        sb.append(", y=");
        sb.append(pairJg.getSecond().floatValue());
        ALogger.i("LinkmicSubtitleUIWidget", StringBuilderCache.release(sb));
        return pairJg;
    }

    @Override // X.InterfaceC672040QHn
    public final void onDragFinish(boolean z) {
        DragContainer dragContainer;
        Pair<Float, Float> pairLJIIIZ;
        Float fValueOf;
        Float fValueOf2;
        InterfaceC1162204Zt<LinkmicSubtitleSettingStatus> interfaceC1162204ZtZk1;
        LinkmicSubtitleSettingStatus value;
        if (z) {
            DragContainer dragContainer2 = this.a;
            if (dragContainer2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(dragContainer2);
            }
            C0Q9C.e.getClass();
            C0C6O c0c6oLIZJ = C0Q9D.LIZJ();
            if (c0c6oLIZJ != null) {
                c0c6oLIZJ.r3();
            }
            DragContainer dragContainer3 = this.a;
            if (dragContainer3 != null) {
                dragContainer3.setTranslationX(0.0f);
                dragContainer3.setTranslationY(0.0f);
            }
            th(v, (Sb() - this.n) - Kg());
        }
        if (isAnchor()) {
            if (C0Q99.LIZ(getRoom()) && (dragContainer = this.a) != null) {
                InterfaceC669880Q9f interfaceC669880Q9f = this.e;
                if (interfaceC669880Q9f != null && (pairLJIIIZ = interfaceC669880Q9f.LJIIIZ(dragContainer)) != null) {
                    C0Q9C.e.getClass();
                    C0C6O c0c6oLIZJ2 = C0Q9D.LIZJ();
                    if (c0c6oLIZJ2 != null) {
                        c0c6oLIZJ2.ne(pairLJIIIZ);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDragFinish, dragContainer x=");
                    DragContainer dragContainer4 = this.a;
                    Integer numValueOf = null;
                    if (dragContainer4 != null) {
                        fValueOf = Float.valueOf(dragContainer4.getX());
                    } else {
                        fValueOf = null;
                    }
                    sb.append(fValueOf);
                    sb.append(", y=");
                    DragContainer dragContainer5 = this.a;
                    if (dragContainer5 != null) {
                        fValueOf2 = Float.valueOf(dragContainer5.getY());
                    } else {
                        fValueOf2 = null;
                    }
                    sb.append(fValueOf2);
                    sb.append(", newPos x=");
                    sb.append(pairLJIIIZ.getFirst().floatValue());
                    sb.append(", y=");
                    sb.append(pairLJIIIZ.getSecond().floatValue());
                    ALogger.i("LinkmicSubtitleUIWidget", StringBuilderCache.release(sb));
                    C0Q9C c0q9cLIZ = C0Q9D.LIZ();
                    if (c0q9cLIZ != null && (interfaceC1162204ZtZk1 = c0q9cLIZ.Zk1()) != null && (value = interfaceC1162204ZtZk1.getValue()) != null) {
                        numValueOf = Integer.valueOf(value.getSubtitleStyle());
                    }
                    List<Integer> listLIZ = LiveInfraPluginProperties.LINKMIC_SUBTITLE_ANCHOR_DRAG_SUBTITLE.LIZ();
                    if (!listLIZ.contains(numValueOf)) {
                        listLIZ.add(numValueOf);
                    }
                } else {
                    return;
                }
            }
        } else {
            this.o = true;
        }
        RxBus.LIZJ().LIZ(new C060O(false));
    }

    public final void th(final float f, final float f2) {
        DragContainer dragContainer = this.a;
        if (dragContainer != null) {
            TimonTransmit.android_view_View_post(dragContainer, new Runnable() { // from class: X.0Q9Y
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DragContainer dragContainer2 = this.a.a;
                    if (dragContainer2 != null) {
                        float f3 = f;
                        float f4 = f2;
                        dragContainer2.setTranslationX(f3);
                        dragContainer2.setTranslationY(f4);
                    }
                }
            });
        }
    }

    public final Pair<Float, Float> Ig(float f, float f2) {
        float fKg;
        int i = v;
        if (f < i) {
            f = i;
        }
        if (f > (C1621630sBy.LJJI() - this.q) - i) {
            f = (C1621630sBy.LJJI() - this.q) - i;
        }
        int i2 = this.l;
        if (f2 < i2) {
            fKg = i2;
        } else {
            fKg = f2;
        }
        if (f2 > (i2 + this.f2010m) - Kg()) {
            fKg = (this.l + this.f2010m) - Kg();
        }
        return TuplesKt.to(Float.valueOf(f), Float.valueOf(fKg));
    }

    @Override // X.C0Q9M
    public final Pair<Float, Float> j4(int i, int i2) {
        Pair<Float, Float> pairLg;
        if ((LinkMicUILayout.isVoiceChat1v8(i) || i == 27) && i2 == LinkmicSubtitleStyle.SHORT.ordinal()) {
            pairLg = Lg();
        } else {
            pairLg = Jg();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AudioSubtitle] subtitleInitPosition dragContainerHeight=");
        sb.append(this.f2010m);
        sb.append(", x=");
        sb.append(pairLg.getFirst().floatValue());
        sb.append(", y=");
        sb.append(pairLg.getSecond().floatValue());
        ALogger.i("LinkmicSubtitleUIWidget", StringBuilderCache.release(sb));
        return pairLg;
    }

    @Override // X.C0Q9M
    public final void D5(int i, int i2, int i3) {
        float translationX;
        ViewGroup viewGroup;
        this.l = i;
        this.f2010m = i2;
        this.n = i3;
        C0Q9S c0q9s = this.e;
        if (c0q9s != null) {
            View view = this.b;
            if (view != null) {
                c0q9s.LJFF(i, view);
            }
            View view2 = this.d;
            if (view2 != null) {
                c0q9s.LIZLLL(this.n, view2);
            }
            Object obj = this.e;
            if ((obj instanceof ViewGroup) && (viewGroup = (ViewGroup) obj) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.a);
            }
            DragContainer dragContainer = this.a;
            if (dragContainer != null) {
                dragContainer.setDragParentView(c0q9s);
                c0q9s.LIZ(dragContainer);
            }
        }
        DragContainer dragContainer2 = this.a;
        float translationY = 0.0f;
        if (dragContainer2 != null) {
            translationX = dragContainer2.getTranslationX();
        } else {
            translationX = 0.0f;
        }
        DragContainer dragContainer3 = this.a;
        if (dragContainer3 != null) {
            translationY = dragContainer3.getTranslationY();
        }
        Pair<Float, Float> pairIg = Ig(translationX, translationY);
        if (pairIg.getFirst().floatValue() == translationX && pairIg.getSecond().floatValue() == translationY) {
            return;
        }
        th(pairIg.getFirst().floatValue(), pairIg.getSecond().floatValue());
    }

    @Override // X.C0Q9M
    public final void h2(float f, float f2, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (C0Q99.LIZ(getRoom())) {
            if (Intrinsics.areEqual(source, "update_position_from_playmode_im") && isAnchor()) {
                return;
            }
            if (Intrinsics.areEqual(source, "update_position_from_playmode_im") && !isAnchor() && this.o) {
                return;
            }
            float fLJJI = C1621630sBy.LJJI() * f;
            float f3 = (this.f2010m * f2) + this.l;
            Pair<Float, Float> pairIg = Ig(fLJJI, f3);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[AudioSubtitle] updateSubtitlePosition, x=");
            sb.append(f);
            sb.append(", y=");
            sb.append(f2);
            sb.append(", screenWidth=");
            sb.append(C1621630sBy.LJJI());
            sb.append(", dragContainerHeight=");
            sb.append(this.f2010m);
            sb.append(", deleteAreaHeight=");
            sb.append(this.l);
            sb.append(", targetX=");
            sb.append(fLJJI);
            sb.append(", targetY=");
            sb.append(f3);
            sb.append(", validX=");
            sb.append(pairIg.getFirst().floatValue());
            sb.append(", validY=");
            sb.append(pairIg.getSecond().floatValue());
            ALogger.i("LinkmicSubtitleUIWidget", StringBuilderCache.release(sb));
            th(pairIg.getFirst().floatValue(), pairIg.getSecond().floatValue());
        }
    }
}
