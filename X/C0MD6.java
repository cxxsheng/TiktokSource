package X;

import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.IMMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MD6, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MD6 extends TextOnlyViewHolder {
    public View T4;
    public final AdapterController<Message> U4;
    public boolean V4;
    public final C0MD4 W4;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder
    public final int r4() {
        return R.id.k8c;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k8b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.T4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = null;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS26S0200000_13(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 103));
        View view2 = this.T4;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreBtnTv");
        } else {
            view = view2;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(view, new View.OnLongClickListener() { // from class: X.051e
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view3) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view3);
                }
                OperateMonitor.onLongClick(view3, ViewOnLongClickListenerC13271051e.class.getName());
                return LIZ(this, view3);
            }

            public static boolean LIZ(ViewOnLongClickListenerC13271051e viewOnLongClickListenerC13271051e, View view3) {
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(viewOnLongClickListenerC13271051e.toString());
                        sb.append(',');
                        if (view3 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view3.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.pun.PunishFoldTextViewHolder$initView$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_vh_punish_PunishFoldTextViewHolder$initView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                C0MD6 c0md6 = viewOnLongClickListenerC13271051e.a;
                Intrinsics.checkNotNull(view3);
                c0md6.handleContentLongClick(view3);
                if (Boolean.TRUE != null) {
                    return true;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        s4(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0MD4] */
    public C0MD6(final View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.U4 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
        this.V4 = true;
        this.W4 = new Runnable() { // from class: X.0MD4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                RecyclerView recyclerView = (RecyclerView) itemView.getParent();
                if (recyclerView == null) {
                    return;
                }
                int height = recyclerView.getHeight();
                int bottom = itemView.getBottom() - height;
                if (height > 0 && bottom > 0) {
                    recyclerView.scrollBy(0, bottom);
                }
            }
        };
    }

    public final void s4(boolean z) {
        if (this.V4 == z) {
            return;
        }
        this.V4 = z;
        View view = null;
        if (z) {
            View view2 = this.T4;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("moreBtnTv");
            } else {
                view = view2;
            }
            view.setVisibility(0);
            IMMsgTextView iMMsgTextView = this.O4;
            if (iMMsgTextView != null) {
                iMMsgTextView.setForceSingleLine(true);
            }
            IMMsgTextView iMMsgTextView2 = this.O4;
            if (iMMsgTextView2 != null) {
                iMMsgTextView2.setMaxWidthPx(DuxUnitExtensionKt.dp2px(80));
                return;
            }
            return;
        }
        View view3 = this.T4;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("moreBtnTv");
        } else {
            view = view3;
        }
        view.setVisibility(8);
        IMMsgTextView iMMsgTextView3 = this.O4;
        if (iMMsgTextView3 != null) {
            iMMsgTextView3.setForceSingleLine(false);
        }
        IMMsgTextView iMMsgTextView4 = this.O4;
        if (iMMsgTextView4 == null) {
            return;
        }
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        iMMsgTextView4.setMaxWidthPx(C1743720vMt.LIZ(0, context, false));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final boolean J2(Message curMsg, boolean z) {
        Intrinsics.checkNotNullParameter(curMsg, "curMsg");
        return !this.V4;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final C571270MLy c571270MLy = (C571270MLy) super.P3(message, baseContent);
        return new InterfaceC1709500uTh() { // from class: X.0uTk
            @Override // X.InterfaceC1709500uTh
            public final boolean LIZ() {
                return c571270MLy.LIZ();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LIZIZ() {
                return false;
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LIZJ() {
                return c571270MLy.LIZJ();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LIZLLL() {
                return c571270MLy.LIZLLL();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJ() {
                return c571270MLy.LJ();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJFF() {
                return c571270MLy.LJFF();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJI() {
                return c571270MLy.LJI();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJII() {
                return c571270MLy.LJII();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIIIZZ() {
                return c571270MLy.LJIIIIZZ();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIIZ() {
                return c571270MLy.LJIIIZ();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIJ() {
                return c571270MLy.LJIIJ();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIJJI() {
                return c571270MLy.LJIIJJI();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                return c571270MLy.LJIIL();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIILIIL() {
                return c571270MLy.LJIILIIL();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIILJJIL() {
                return c571270MLy.LJIILJJIL();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIILL() {
                return c571270MLy.LJIILL();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIILLIIL() {
                return c571270MLy.LJIILLIIL();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIIZILJ() {
                return c571270MLy.LJIIZILJ();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIJ() {
                return c571270MLy.LJIJ();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIJI() {
                return c571270MLy.LJIJI();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIJJ() {
                return c571270MLy.LJIJJ();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIJJLI() {
                return c571270MLy.LJIJJLI();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJIL() {
                return c571270MLy.LJIL();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJJ() {
                return c571270MLy.LJJ();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJJI() {
                return c571270MLy.LJJI();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean LJJIFFI() {
                return c571270MLy.LJJIFFI();
            }

            @Override // X.InterfaceC1709500uTh
            public final boolean x0() {
                return c571270MLy.x0();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder, com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final /* bridge */ /* synthetic */ void r2(SplitDataEx splitDataEx, int i, List list) {
        r2((C573750MVm) splitDataEx, i, list);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.textd.TextOnlyViewHolder
    /* renamed from: o4 */
    public final void r2(C573750MVm item, int i, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        s4(C577270Mdm.LIZ(item.LIZ, context));
        super.r2(item, i, payloads);
    }
}
