package Y;

import X.C0QPQ;
import X.C0XNL;
import X.C1431610nFU;
import X.C1431860nFt;
import X.C1432030nGA;
import X.C1432050nGC;
import X.C1435160nLD;
import X.C1435200nLH;
import X.C1435400nLb;
import X.InterfaceC1360980lPZ;
import X.InterfaceC1432340nGf;
import android.view.View;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.base.RenderTriggerType;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener;
import com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class ACListenerS18S0201000_30 implements View.OnClickListener {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$0(ACListenerS18S0201000_30 aCListenerS18S0201000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS18S0201000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS18S0201000_30.class.getName());
            LIZ$0(aCListenerS18S0201000_30, view);
        }
    }

    public static final void onClick$1(ACListenerS18S0201000_30 aCListenerS18S0201000_30, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$1(aCListenerS18S0201000_30, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS18S0201000_30.class.getName());
            LIZ$1(aCListenerS18S0201000_30, view);
        }
    }

    public static void LIZ$0(ACListenerS18S0201000_30 aCListenerS18S0201000_30, View view) {
        C1435160nLD c1435160nLD = (C1435160nLD) aCListenerS18S0201000_30.l0;
        int i = c1435160nLD.f;
        if (i >= 0 && i < c1435160nLD.getItemCount()) {
            C1435160nLD c1435160nLD2 = (C1435160nLD) aCListenerS18S0201000_30.l0;
            c1435160nLD2.notifyItemChanged(c1435160nLD2.f);
        }
        ((C1435160nLD) aCListenerS18S0201000_30.l0).f = ((C1435200nLH) aCListenerS18S0201000_30.l1).getAdapterPosition();
        C1435160nLD c1435160nLD3 = (C1435160nLD) aCListenerS18S0201000_30.l0;
        int i2 = c1435160nLD3.f;
        String simpleName = null;
        if (i2 >= 0 && i2 <= ((ArrayList) c1435160nLD3.d).size()) {
            if (aCListenerS18S0201000_30.i2 == 0) {
                C0QPQ c0qpq = ((C1435160nLD) aCListenerS18S0201000_30.l0).g;
                if (c0qpq != null) {
                    c0qpq.LIZ(null);
                }
            } else {
                Sticker sticker = (Sticker) ((ArrayList) ((C1435160nLD) aCListenerS18S0201000_30.l0).d).get(r0.f - 1);
                List<String> list = LiveEffectContext.LJII;
                if (C1435400nLb.LIZ(((C1435160nLD) aCListenerS18S0201000_30.l0).b).LIZIZ().getLiveComposerPresenter().H4(sticker)) {
                    C0QPQ c0qpq2 = ((C1435160nLD) aCListenerS18S0201000_30.l0).g;
                    if (c0qpq2 != null) {
                        c0qpq2.LIZ(sticker);
                    }
                }
            }
            C1435160nLD c1435160nLD4 = (C1435160nLD) aCListenerS18S0201000_30.l0;
            c1435160nLD4.notifyItemChanged(c1435160nLD4.f);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS18S0201000_30.toString());
                sb.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.makeups.LiveMakeupsBeautyAdapter$onBindViewHolder$3", "com_bytedance_android_live_effect_beauty_makeups_LiveMakeupsBeautyAdapter$onBindViewHolder$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ$1(ACListenerS18S0201000_30 aCListenerS18S0201000_30, View view) {
        String simpleName;
        boolean z;
        final Sticker sticker = (Sticker) ((ArrayList) ((C1432030nGA) aCListenerS18S0201000_30.l0).e).get(aCListenerS18S0201000_30.i2);
        if (sticker != null) {
            long id = sticker.getId();
            C1432030nGA c1432030nGA = (C1432030nGA) aCListenerS18S0201000_30.l0;
            if (id != c1432030nGA.d) {
                InterfaceC1432340nGf interfaceC1432340nGf = c1432030nGA.b;
                String realId = sticker.getRealId();
                String tagsUpdatedAt = sticker.getTagsUpdatedAt();
                final C1432030nGA c1432030nGA2 = (C1432030nGA) aCListenerS18S0201000_30.l0;
                final C1432050nGC c1432050nGC = (C1432050nGC) aCListenerS18S0201000_30.l1;
                interfaceC1432340nGf.LIZIZ(realId, tagsUpdatedAt, new IUpdateTagListener() { // from class: X.0nFc
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IUpdateTagListener
                    public final void onFinally() {
                        C1432030nGA c1432030nGA3 = c1432030nGA2;
                        Sticker sticker2 = sticker;
                        final C1432050nGC c1432050nGC2 = c1432050nGC;
                        c1432030nGA3.LLLLJI(sticker2, new IIsTagNeedUpdatedListener() { // from class: X.0nFd
                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
                            public final void onTagNeedNotUpdate() {
                                View view2 = c1432050nGC2.e;
                                if (view2 != null) {
                                    view2.setVisibility(8);
                                }
                            }

                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IIsTagNeedUpdatedListener
                            public final void onTagNeedUpdate() {
                                View view2 = c1432050nGC2.e;
                                if (view2 != null) {
                                    view2.setVisibility(0);
                                }
                            }
                        });
                    }
                });
                if (LiveEffectSettings.LIVE_EFFECT_REPORT_FIRST_FRAME_RENDER_LOG.getValue().booleanValue()) {
                    C1432030nGA c1432030nGA3 = (C1432030nGA) aCListenerS18S0201000_30.l0;
                    C1431610nFU c1431610nFU = new C1431610nFU();
                    c1431610nFU.LJFF = System.currentTimeMillis();
                    c1431610nFU.LIZLLL = RenderTriggerType.SelectByUser;
                    c1432030nGA3.o = c1431610nFU;
                }
                C1432030nGA c1432030nGA4 = (C1432030nGA) aCListenerS18S0201000_30.l0;
                c1432030nGA4.n = true;
                if (!c1432030nGA4.b.H4(sticker) && ((C1432030nGA) aCListenerS18S0201000_30.l0).d != sticker.getId()) {
                    ((C1432030nGA) aCListenerS18S0201000_30.l0).k.put(Long.valueOf(sticker.getId()), Long.valueOf(System.currentTimeMillis()));
                    C1432030nGA c1432030nGA5 = (C1432030nGA) aCListenerS18S0201000_30.l0;
                    c1432030nGA5.i = sticker;
                    ((ArrayList) c1432030nGA5.j).add(Long.valueOf(sticker.getId()));
                    C1432030nGA c1432030nGA6 = (C1432030nGA) aCListenerS18S0201000_30.l0;
                    c1432030nGA6.b.E4(c1432030nGA6, sticker, C1431860nFt.LIZJ);
                } else {
                    C1432030nGA c1432030nGA7 = (C1432030nGA) aCListenerS18S0201000_30.l0;
                    long j = c1432030nGA7.d;
                    c1432030nGA7.d = sticker.getId();
                    if (((ArrayList) ((C1432030nGA) aCListenerS18S0201000_30.l0).f).contains(Long.valueOf(j))) {
                        int iIndexOf = ((ArrayList) ((C1432030nGA) aCListenerS18S0201000_30.l0).f).indexOf(Long.valueOf(j));
                        if (iIndexOf >= 0) {
                            ((C1432030nGA) aCListenerS18S0201000_30.l0).notifyItemChanged(iIndexOf, 1);
                        }
                    }
                    C1432030nGA c1432030nGA8 = (C1432030nGA) aCListenerS18S0201000_30.l0;
                    C1432050nGC c1432050nGC2 = (C1432050nGC) aCListenerS18S0201000_30.l1;
                    if (c1432030nGA8.d != 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    c1432030nGA8.LLLLLIL(c1432050nGC2, sticker, z);
                    C1432030nGA c1432030nGA9 = (C1432030nGA) aCListenerS18S0201000_30.l0;
                    C1431610nFU c1431610nFU2 = c1432030nGA9.o;
                    if (c1431610nFU2 != null) {
                        c1431610nFU2.LJI = System.currentTimeMillis();
                        c1431610nFU2.LJ = true;
                        c1431610nFU2.LIZIZ = sticker;
                        String str = c1432030nGA9.c;
                        Intrinsics.checkNotNullParameter(str, "<set-?>");
                        c1431610nFU2.LIZJ = str;
                    }
                    C1432030nGA c1432030nGA10 = (C1432030nGA) aCListenerS18S0201000_30.l0;
                    InterfaceC1360980lPZ interfaceC1360980lPZ = c1432030nGA10.g;
                    if (interfaceC1360980lPZ != null) {
                        interfaceC1360980lPZ.LIZ(sticker, c1432030nGA10.o);
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS18S0201000_30.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.bea.st.LiveStickerListAdapter$onBindViewHolder$5", "com_bytedance_android_live_effect_beauty_sticker_LiveStickerListAdapter$onBindViewHolder$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS18S0201000_30(int i, Object obj, Object obj2, int i2) {
        this.$t = i2;
        this.l0 = obj2;
        this.l1 = obj;
        this.i2 = i;
    }
}
