package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.larus.business.markdown.api.model.MarkdownContent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.markdown.IMMarkDownMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.PlogStreamDotSpanProvider;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemTextContent;
import com.ss.android.ugc.aweme.im.sdk.chat.view.selectabletext.TextSelectHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vPv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745600vPv extends AbstractC1745650vQ0<PlogItemTextContent> {
    public PlogItemTextContent LJFF;
    public IMMarkDownMsgTextView LJI;
    public PlogStreamDotSpanProvider LJII;
    public MarkdownContent LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public final C1745720vQ7 LJIIJJI;

    @Override // X.AbstractC1745650vQ0
    public final void LIZJ() {
        TextSelectHelper textSelectHelper;
        IMMarkDownMsgTextView iMMarkDownMsgTextView = this.LJI;
        if (iMMarkDownMsgTextView != null && (textSelectHelper = iMMarkDownMsgTextView.f) != null) {
            textSelectHelper.hideSelection();
        }
    }

    @Override // X.AbstractC1745650vQ0
    public final View LIZIZ() throws Throwable {
        IMMarkDownMsgTextView iMMarkDownMsgTextView;
        long jCurrentTimeMillis = System.currentTimeMillis();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d1941, null, false);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            iMMarkDownMsgTextView = (IMMarkDownMsgTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tqh);
        } else {
            iMMarkDownMsgTextView = null;
        }
        this.LJI = iMMarkDownMsgTextView;
        if (iMMarkDownMsgTextView != null) {
            iMMarkDownMsgTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f060198));
        }
        this.LIZLLL = this.LJI;
        IMModuleTag iMModuleTag = IMModuleTag.FORMAT_PLOG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextPlogCell prepareView cost ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0vQ7] */
    public C1745600vPv(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIIJJI = new InterfaceC1725800utz() { // from class: X.0vQ7
            @Override // X.InterfaceC1725800utz
            public final void LIZ() {
                IMMarkDownMsgTextView iMMarkDownMsgTextView;
                C1CRP richTextSpanInterceptNoTextView;
                C1745600vPv c1745600vPv = this.LIZ;
                if (c1745600vPv.LJIIIZ && c1745600vPv.LJIIJ && (iMMarkDownMsgTextView = c1745600vPv.LJI) != null && (richTextSpanInterceptNoTextView = iMMarkDownMsgTextView.getRichTextSpanInterceptNoTextView()) != null) {
                    richTextSpanInterceptNoTextView.setMarkdown(this.LIZ.LJIIIIZZ);
                }
            }
        };
    }

    @Override // X.AbstractC1745650vQ0
    public final void LJ(final C1745670vQ2 plogCellData) {
        Intrinsics.checkNotNullParameter(plogCellData, "plogCellData");
        this.LJ = new InterfaceC1745750vQA() { // from class: X.0vQ4
            @Override // X.InterfaceC1745750vQA
            public final /* synthetic */ void LIZ(MotionEvent motionEvent) {
            }

            @Override // X.InterfaceC1745750vQA
            public final void LIZIZ(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
            }

            @Override // X.InterfaceC1745750vQA
            public /* bridge */ /* synthetic */ void onDeliverEvent(MotionEvent motionEvent) {
                C1745760vQB.LIZ(this, motionEvent);
            }

            @Override // X.InterfaceC1745750vQA
            public final void onDoubleClick(MotionEvent motionEvent) {
                CellInteract cellInteractLIZ;
                if (motionEvent != null && (cellInteractLIZ = plogCellData.LJI.LIZ()) != null) {
                    cellInteractLIZ.LJJIIZI(motionEvent);
                }
            }
        };
        if (plogCellData.LIZJ) {
            IMMarkDownMsgTextView iMMarkDownMsgTextView = this.LJI;
            if (iMMarkDownMsgTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(iMMarkDownMsgTextView, new View.OnLongClickListener() { // from class: X.0BDk
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view);
                        }
                        OperateMonitor.onLongClick(view, ViewOnLongClickListenerC288770BDk.class.getName());
                        return LIZ(this, view);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC288770BDk viewOnLongClickListenerC288770BDk, View view) {
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC288770BDk.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.plog.plogcell.TextQuotePlogBlock$setTouchListener$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_plog_plogcell_TextQuotePlogBlock$setTouchListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        IMMarkDownMsgTextView iMMarkDownMsgTextView2 = viewOnLongClickListenerC288770BDk.a.LJI;
                        if (iMMarkDownMsgTextView2 != null) {
                            C1745670vQ2 c1745670vQ2 = plogCellData;
                            C2297151Ep4.LIZ(iMMarkDownMsgTextView2, c1745670vQ2.LIZ, c1745670vQ2.LJI, false);
                        }
                        if (Boolean.TRUE != null) {
                            return true;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                });
            }
            View view = this.LIZJ;
            if (view != null) {
                view.setEnabled(true);
                return;
            }
            return;
        }
        IMMarkDownMsgTextView iMMarkDownMsgTextView2 = this.LJI;
        if (iMMarkDownMsgTextView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(iMMarkDownMsgTextView2, null);
        }
        View view2 = this.LIZJ;
        if (view2 == null) {
            return;
        }
        view2.setEnabled(false);
    }

    public final void LJFF(PlogStreamDotSpanProvider plogStreamDotSpanProvider) {
        PlogStreamDotSpanProvider plogStreamDotSpanProvider2 = this.LJII;
        if (plogStreamDotSpanProvider2 != null) {
            C1745720vQ7 updater = this.LJIIJJI;
            Intrinsics.checkNotNullParameter(updater, "updater");
            plogStreamDotSpanProvider2.LIZLLL.remove(updater);
        }
        if (plogStreamDotSpanProvider == null) {
            this.LJIIIZ = false;
            this.LJII = null;
            return;
        }
        this.LJII = plogStreamDotSpanProvider;
        this.LJIIIZ = true;
        C1745720vQ7 updater2 = this.LJIIJJI;
        Intrinsics.checkNotNullParameter(updater2, "updater");
        plogStreamDotSpanProvider.LIZLLL.add(updater2);
    }
}
