package Y;

import X.AbstractC1437180nOT;
import X.AbstractC1437200nOV;
import X.C0XNL;
import X.C1435400nLb;
import X.InterfaceC1436020nMb;
import X.InterfaceC1437160nOR;
import X.InterfaceC676600QZb;
import android.view.View;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.beauty.body.LiveBodyBeautyAdapter;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyAdapter;
import com.bytedance.android.live.effect.beauty.smallitem.LiveSmallItemBeautyTemplateAdapter;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* loaded from: classes25.dex */
public class ACListenerS3S0310000_30 implements View.OnClickListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
            case 2:
                onClick$2(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS3S0310000_30 aCListenerS3S0310000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS3S0310000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0310000_30.class.getName());
            LIZ$0(aCListenerS3S0310000_30, view);
        }
    }

    public static final void onClick$1(ACListenerS3S0310000_30 aCListenerS3S0310000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS3S0310000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0310000_30.class.getName());
            LIZ$1(aCListenerS3S0310000_30, view);
        }
    }

    public static final void onClick$2(ACListenerS3S0310000_30 aCListenerS3S0310000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$2(aCListenerS3S0310000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS3S0310000_30.class.getName());
            LIZ$2(aCListenerS3S0310000_30, view);
        }
    }

    public static void LIZ$0(ACListenerS3S0310000_30 aCListenerS3S0310000_30, View view) {
        String simpleName;
        InterfaceC1436020nMb interfaceC1436020nMb;
        List<Sticker> subStickers;
        List<Sticker> subStickers2;
        if (((LiveBodyBeautyAdapter) aCListenerS3S0310000_30.l0).d) {
            int adapterPosition = ((AbstractC1437180nOT) aCListenerS3S0310000_30.l1).getAdapterPosition();
            if (((LiveBodyBeautyAdapter) aCListenerS3S0310000_30.l0).LLLLJI()) {
                adapterPosition--;
            }
            if (adapterPosition >= 0 && adapterPosition < ((ArrayList) ((LiveBodyBeautyAdapter) aCListenerS3S0310000_30.l0).f).size()) {
                List<String> list = LiveEffectContext.LJII;
                if ((C1435400nLb.LIZ(((LiveBodyBeautyAdapter) aCListenerS3S0310000_30.l0).c).LIZIZ().getLiveComposerPresenter().H4((Sticker) ((ArrayList) ((LiveBodyBeautyAdapter) aCListenerS3S0310000_30.l0).f).get(adapterPosition)) || aCListenerS3S0310000_30.z3) && ((!aCListenerS3S0310000_30.z3 && ((subStickers2 = ((Sticker) ((ArrayList) ((LiveBodyBeautyAdapter) aCListenerS3S0310000_30.l0).f).get(adapterPosition)).getSubStickers()) == null || !(!subStickers2.isEmpty()))) || !((Boolean) ((Function1) aCListenerS3S0310000_30.l2).invoke(((ArrayList) ((LiveBodyBeautyAdapter) aCListenerS3S0310000_30.l0).f).get(adapterPosition))).booleanValue())) {
                    int adapterPosition2 = ((LiveBodyBeautyAdapter) aCListenerS3S0310000_30.l0).h + (((AbstractC1437180nOT) aCListenerS3S0310000_30.l1).getAdapterPosition() - adapterPosition);
                    if (adapterPosition2 >= 0 && adapterPosition2 < ((LiveBodyBeautyAdapter) aCListenerS3S0310000_30.l0).getItemCount()) {
                        ((LiveBodyBeautyAdapter) aCListenerS3S0310000_30.l0).notifyItemChanged(adapterPosition2);
                    }
                    LiveBodyBeautyAdapter liveBodyBeautyAdapter = (LiveBodyBeautyAdapter) aCListenerS3S0310000_30.l0;
                    liveBodyBeautyAdapter.h = adapterPosition;
                    if (aCListenerS3S0310000_30.z3) {
                        liveBodyBeautyAdapter.j.put(adapterPosition, Boolean.TRUE);
                        if (((Sticker) ((ArrayList) ((LiveBodyBeautyAdapter) aCListenerS3S0310000_30.l0).f).get(adapterPosition)).getSubStickers() != null) {
                            if (((LiveBodyBeautyAdapter) aCListenerS3S0310000_30.l0).LLLLIL(adapterPosition) >= 0 && (subStickers = ((Sticker) ((ArrayList) ((LiveBodyBeautyAdapter) aCListenerS3S0310000_30.l0).f).get(adapterPosition)).getSubStickers()) != null) {
                                subStickers.size();
                            }
                        }
                    } else {
                        InterfaceC1436020nMb interfaceC1436020nMb2 = liveBodyBeautyAdapter.i;
                        if (interfaceC1436020nMb2 != null) {
                            interfaceC1436020nMb2.LIZ((Sticker) ((ArrayList) liveBodyBeautyAdapter.f).get(adapterPosition));
                        }
                    }
                    LiveBodyBeautyAdapter liveBodyBeautyAdapter2 = (LiveBodyBeautyAdapter) aCListenerS3S0310000_30.l0;
                    liveBodyBeautyAdapter2.d = true;
                    InterfaceC1436020nMb interfaceC1436020nMb3 = liveBodyBeautyAdapter2.i;
                    if (interfaceC1436020nMb3 != null) {
                        interfaceC1436020nMb3.LIZIZ(true);
                    }
                    LiveBodyBeautyAdapter liveBodyBeautyAdapter3 = (LiveBodyBeautyAdapter) aCListenerS3S0310000_30.l0;
                    if (liveBodyBeautyAdapter3.e && (interfaceC1436020nMb = liveBodyBeautyAdapter3.i) != null) {
                        interfaceC1436020nMb.LIZJ((Sticker) ((ArrayList) liveBodyBeautyAdapter3.f).get(adapterPosition));
                    }
                    ((LiveBodyBeautyAdapter) aCListenerS3S0310000_30.l0).notifyItemChanged(((AbstractC1437180nOT) aCListenerS3S0310000_30.l1).getAdapterPosition());
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0310000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.body.LiveBodyBeautyAdapter$onBindBeautyItemViewHolder$5", "com_bytedance_android_live_effect_beauty_body_LiveBodyBeautyAdapter$onBindBeautyItemViewHolder$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS3S0310000_30 aCListenerS3S0310000_30, View view) {
        String simpleName;
        int adapterPosition;
        List<Sticker> subStickers;
        List<Sticker> subStickers2;
        if (((LiveSmallItemBeautyTemplateAdapter) aCListenerS3S0310000_30.l0).d && (adapterPosition = ((AbstractC1437200nOV) aCListenerS3S0310000_30.l1).getAdapterPosition() - 1) >= 0 && adapterPosition < ((ArrayList) ((LiveSmallItemBeautyTemplateAdapter) aCListenerS3S0310000_30.l0).e).size()) {
            List<String> list = LiveEffectContext.LJII;
            if ((C1435400nLb.LIZ(((LiveSmallItemBeautyTemplateAdapter) aCListenerS3S0310000_30.l0).c).LIZIZ().getLiveComposerPresenter().H4((Sticker) ((ArrayList) ((LiveSmallItemBeautyTemplateAdapter) aCListenerS3S0310000_30.l0).e).get(adapterPosition)) || aCListenerS3S0310000_30.z3) && ((!aCListenerS3S0310000_30.z3 && ((subStickers2 = ((Sticker) ((ArrayList) ((LiveSmallItemBeautyTemplateAdapter) aCListenerS3S0310000_30.l0).e).get(adapterPosition)).getSubStickers()) == null || !(!subStickers2.isEmpty()))) || !((Boolean) ((Function1) aCListenerS3S0310000_30.l2).invoke(((ArrayList) ((LiveSmallItemBeautyTemplateAdapter) aCListenerS3S0310000_30.l0).e).get(adapterPosition))).booleanValue())) {
                LiveSmallItemBeautyTemplateAdapter liveSmallItemBeautyTemplateAdapter = (LiveSmallItemBeautyTemplateAdapter) aCListenerS3S0310000_30.l0;
                liveSmallItemBeautyTemplateAdapter.h = adapterPosition;
                if (aCListenerS3S0310000_30.z3) {
                    liveSmallItemBeautyTemplateAdapter.j.put(adapterPosition, Boolean.TRUE);
                    LiveSmallItemBeautyTemplateAdapter liveSmallItemBeautyTemplateAdapter2 = (LiveSmallItemBeautyTemplateAdapter) aCListenerS3S0310000_30.l0;
                    InterfaceC1437160nOR interfaceC1437160nOR = liveSmallItemBeautyTemplateAdapter2.i;
                    if (interfaceC1437160nOR != null) {
                        interfaceC1437160nOR.LIZJ(liveSmallItemBeautyTemplateAdapter2.h);
                    }
                    if (((Sticker) ((ArrayList) ((LiveSmallItemBeautyTemplateAdapter) aCListenerS3S0310000_30.l0).e).get(adapterPosition)).getSubStickers() != null) {
                        if (((LiveSmallItemBeautyTemplateAdapter) aCListenerS3S0310000_30.l0).LLLLIL(adapterPosition) >= 0 && (subStickers = ((Sticker) ((ArrayList) ((LiveSmallItemBeautyTemplateAdapter) aCListenerS3S0310000_30.l0).e).get(adapterPosition)).getSubStickers()) != null) {
                            subStickers.size();
                        }
                    }
                } else {
                    InterfaceC1437160nOR interfaceC1437160nOR2 = liveSmallItemBeautyTemplateAdapter.i;
                    if (interfaceC1437160nOR2 != null) {
                        interfaceC1437160nOR2.LIZ((Sticker) ((ArrayList) liveSmallItemBeautyTemplateAdapter.e).get(adapterPosition));
                    }
                }
                LiveSmallItemBeautyTemplateAdapter liveSmallItemBeautyTemplateAdapter3 = (LiveSmallItemBeautyTemplateAdapter) aCListenerS3S0310000_30.l0;
                liveSmallItemBeautyTemplateAdapter3.d = true;
                InterfaceC1437160nOR interfaceC1437160nOR3 = liveSmallItemBeautyTemplateAdapter3.i;
                if (interfaceC1437160nOR3 != null) {
                    interfaceC1437160nOR3.LIZIZ(true);
                }
                LiveSmallItemBeautyTemplateAdapter liveSmallItemBeautyTemplateAdapter4 = (LiveSmallItemBeautyTemplateAdapter) aCListenerS3S0310000_30.l0;
                InterfaceC1437160nOR interfaceC1437160nOR4 = liveSmallItemBeautyTemplateAdapter4.i;
                if (interfaceC1437160nOR4 != null) {
                    interfaceC1437160nOR4.LIZLLL(adapterPosition + 1, (Sticker) ((ArrayList) liveSmallItemBeautyTemplateAdapter4.e).get(adapterPosition));
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0310000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.sma62.LiveSmallItemBeautyTemplateAdapter$onBindBeautyItemViewHolder$5", "com_bytedance_android_live_effect_beauty_smallitem_LiveSmallItemBeautyTemplateAdapter$onBindBeautyItemViewHolder$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$2(ACListenerS3S0310000_30 aCListenerS3S0310000_30, View view) {
        String simpleName;
        List<Sticker> subStickers;
        List<Sticker> subStickers2;
        if (((LiveSmallItemBeautyAdapter) aCListenerS3S0310000_30.l0).d) {
            int adapterPosition = ((AbstractC1437180nOT) aCListenerS3S0310000_30.l1).getAdapterPosition();
            if (((LiveSmallItemBeautyAdapter) aCListenerS3S0310000_30.l0).LLLLJI()) {
                adapterPosition--;
            }
            if (adapterPosition >= 0 && adapterPosition < ((ArrayList) ((LiveSmallItemBeautyAdapter) aCListenerS3S0310000_30.l0).f).size()) {
                List<String> list = LiveEffectContext.LJII;
                if ((C1435400nLb.LIZ(((LiveSmallItemBeautyAdapter) aCListenerS3S0310000_30.l0).c).LIZIZ().getLiveComposerPresenter().H4((Sticker) ((ArrayList) ((LiveSmallItemBeautyAdapter) aCListenerS3S0310000_30.l0).f).get(adapterPosition)) || aCListenerS3S0310000_30.z3) && ((!aCListenerS3S0310000_30.z3 && ((subStickers2 = ((Sticker) ((ArrayList) ((LiveSmallItemBeautyAdapter) aCListenerS3S0310000_30.l0).f).get(adapterPosition)).getSubStickers()) == null || !(!subStickers2.isEmpty()))) || !((Boolean) ((Function1) aCListenerS3S0310000_30.l2).invoke(((ArrayList) ((LiveSmallItemBeautyAdapter) aCListenerS3S0310000_30.l0).f).get(adapterPosition))).booleanValue())) {
                    int adapterPosition2 = ((LiveSmallItemBeautyAdapter) aCListenerS3S0310000_30.l0).g + (((AbstractC1437180nOT) aCListenerS3S0310000_30.l1).getAdapterPosition() - adapterPosition);
                    if (adapterPosition2 >= 0 && adapterPosition2 < ((LiveSmallItemBeautyAdapter) aCListenerS3S0310000_30.l0).getItemCount()) {
                        ((LiveSmallItemBeautyAdapter) aCListenerS3S0310000_30.l0).notifyItemChanged(adapterPosition2);
                    }
                    LiveSmallItemBeautyAdapter liveSmallItemBeautyAdapter = (LiveSmallItemBeautyAdapter) aCListenerS3S0310000_30.l0;
                    liveSmallItemBeautyAdapter.g = adapterPosition;
                    if (aCListenerS3S0310000_30.z3) {
                        liveSmallItemBeautyAdapter.i.put(adapterPosition, Boolean.TRUE);
                        if (((Sticker) ((ArrayList) ((LiveSmallItemBeautyAdapter) aCListenerS3S0310000_30.l0).f).get(adapterPosition)).getSubStickers() != null) {
                            if (((LiveSmallItemBeautyAdapter) aCListenerS3S0310000_30.l0).LLLLIL(adapterPosition) >= 0 && (subStickers = ((Sticker) ((ArrayList) ((LiveSmallItemBeautyAdapter) aCListenerS3S0310000_30.l0).f).get(adapterPosition)).getSubStickers()) != null) {
                                subStickers.size();
                            }
                        }
                    } else {
                        InterfaceC676600QZb interfaceC676600QZb = liveSmallItemBeautyAdapter.h;
                        if (interfaceC676600QZb != null) {
                            interfaceC676600QZb.LIZ((Sticker) ((ArrayList) liveSmallItemBeautyAdapter.f).get(adapterPosition));
                        }
                    }
                    LiveSmallItemBeautyAdapter liveSmallItemBeautyAdapter2 = (LiveSmallItemBeautyAdapter) aCListenerS3S0310000_30.l0;
                    liveSmallItemBeautyAdapter2.d = true;
                    InterfaceC676600QZb interfaceC676600QZb2 = liveSmallItemBeautyAdapter2.h;
                    if (interfaceC676600QZb2 != null) {
                        interfaceC676600QZb2.LIZIZ(true);
                    }
                    ((LiveSmallItemBeautyAdapter) aCListenerS3S0310000_30.l0).notifyItemChanged(((AbstractC1437180nOT) aCListenerS3S0310000_30.l1).getAdapterPosition());
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS3S0310000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.sma62.LiveSmallItemBeautyAdapter$onBindBeautyItemViewHolder$5", "com_bytedance_android_live_effect_beauty_smallitem_LiveSmallItemBeautyAdapter$onBindBeautyItemViewHolder$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ACListenerS3S0310000_30(Object obj, LiveBodyBeautyAdapter liveBodyBeautyAdapter, AbstractC1437180nOT abstractC1437180nOT, boolean z, Function1<? super Sticker, Boolean> function1) {
        this.$t = function1;
        this.l0 = obj;
        this.l1 = liveBodyBeautyAdapter;
        this.z3 = abstractC1437180nOT;
        this.l2 = z;
    }
}
