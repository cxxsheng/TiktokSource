package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.PlogMsgCodeSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemImageContent;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vPy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1745630vPy extends AbstractC1745650vQ0<PlogItemImageContent> {
    public PlogItemImageContent LJFF;
    public ImageView LJI;
    public int LJII;
    public final AbstractC1714740uc9 LJIIIIZZ;
    public final AdapterController<Message> LJIIIZ;
    public final SessionInfo LJIIJ;

    @Override // X.AbstractC1745650vQ0
    public final View LIZIZ() throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d1967, null, false);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lg__res_0x7f0a4df3);
        this.LJI = imageView;
        this.LIZLLL = imageView;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1745630vPy(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LJIIIIZZ = (AbstractC1714740uc9) InjectionViewModelKt.LIZIZ(context, "message_model");
        this.LJIIIZ = (AdapterController) InjectionViewModelKt.LIZIZ(context, "DelegateAdapter");
        this.LJIIJ = (SessionInfo) InjectionViewModelKt.LIZIZ(context, "sessionInfo");
    }

    @Override // X.AbstractC1745650vQ0
    public final void LJ(final C1745670vQ2 plogCellData) {
        Intrinsics.checkNotNullParameter(plogCellData, "plogCellData");
        this.LJ = new InterfaceC1745750vQA() { // from class: X.0vPx
            @Override // X.InterfaceC1745750vQA
            public final /* synthetic */ void LIZ(MotionEvent motionEvent) {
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

            @Override // X.InterfaceC1745750vQA
            public final void LIZIZ(MotionEvent event) {
                Long lValueOf;
                List<Message> listEmptyList;
                Intrinsics.checkNotNullParameter(event, "event");
                if (!((C575190MaQ) PlogMsgCodeSettings.LIZIZ.getValue()).LIZIZ()) {
                    return;
                }
                C1745630vPy c1745630vPy = this.LIZ;
                View view = c1745630vPy.LIZJ;
                if (view != null) {
                    C1745670vQ2 c1745670vQ2 = plogCellData;
                    Context context = c1745630vPy.LIZ;
                    Message message = c1745670vQ2.LIZ;
                    if (message != null) {
                        lValueOf = Long.valueOf(message.getMsgId());
                    } else {
                        lValueOf = null;
                    }
                    String strValueOf = String.valueOf(lValueOf);
                    AbstractC1714740uc9 abstractC1714740uc9 = c1745630vPy.LJIIIIZZ;
                    SessionInfo sessionInfo = c1745630vPy.LJIIJ;
                    AdapterController<Message> adapterController = c1745630vPy.LJIIIZ;
                    if (adapterController == null || (listEmptyList = adapterController.LJIILLIIL(AdapterController.TypeEnum.IN_MEMORY)) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    C1732480v4l c1732480v4l = new C1732480v4l();
                    c1732480v4l.LIZ = c1745670vQ2.LIZIZ + 1;
                    C1732430v4g.LIZLLL(view, context, message, strValueOf, false, abstractC1714740uc9, sessionInfo, listEmptyList, null, false, false, null, c1732480v4l);
                }
                EventBusWrapper.post(new C1707580uQb(plogCellData.LIZ, "chat", "pic"));
            }
        };
        if (plogCellData.LIZJ) {
            ImageView imageView = this.LJI;
            if (imageView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(imageView, new View.OnLongClickListener() { // from class: X.0BDf
                    @Override // android.view.View.OnLongClickListener
                    public final boolean onLongClick(View view) {
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            return LIZ(this, view);
                        }
                        OperateMonitor.onLongClick(view, ViewOnLongClickListenerC288720BDf.class.getName());
                        return LIZ(this, view);
                    }

                    public static boolean LIZ(ViewOnLongClickListenerC288720BDf viewOnLongClickListenerC288720BDf, View view) {
                        CellInteract cellInteractLIZ;
                        String simpleName;
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",3,");
                                sb.append(viewOnLongClickListenerC288720BDf.toString());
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
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.plog.plogcell.ImagePlogBlock$setTouchListener$2", "com_ss_android_ugc_aweme_im_business_chat_msgcell_common_content_root_plog_plogcell_ImagePlogBlock$setTouchListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        View contentView = plogCellData.LJI.getContentView();
                        if (contentView != null && (cellInteractLIZ = plogCellData.LJI.LIZ()) != null) {
                            cellInteractLIZ.LJJJLL(contentView);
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
        ImageView imageView2 = this.LJI;
        if (imageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(imageView2, null);
        }
        View view2 = this.LIZJ;
        if (view2 == null) {
            return;
        }
        view2.setEnabled(false);
    }
}
