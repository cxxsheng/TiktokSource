package com.bytedance.android.live.soloktv.controller;

import X.AbstractC653120Pcp;
import X.C0PYM;
import X.C1295704vQ;
import X.C652020Pb3;
import X.C652240PbP;
import X.C652600Pbz;
import X.C658310PlC;
import X.InterfaceC650530PWu;
import X.InterfaceC652080Pb9;
import Y.ACListenerS52S0100000_15;
import Y.AObjectS153S0100000_15;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ktv.common.tuningpanel.view.TuningPanelDialog;
import com.bytedance.android.live.soloktv.record.SoloKtvRecordManager;
import com.bytedance.android.live.soloktv.tuningpanel.callback.SoloKtvTuningButtonOuterCallback;
import com.bytedance.android.live.soloktv.tuningpanel.manager.SoloKtvTuningDataContext;
import com.bytedance.android.live.soloktv.view.MusicControlItem;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class AdjustActionHandler extends AbsMultiSingActionHandler<AbstractC653120Pcp> {
    public final Context activityContext;
    public MusicControlItem controlButton;
    public TuningPanelDialog tuningPanelDialog;

    public final Context getActivityContext() {
        return this.activityContext;
    }

    @Override // com.bytedance.android.live.soloktv.controller.MultiActionHandler
    public List<Class<? extends AbstractC653120Pcp>> declareAction() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(C652240PbP.class);
        arrayList.add(C652600Pbz.class);
        return arrayList;
    }

    @Override // com.bytedance.android.live.soloktv.controller.AbsMultiSingActionHandler
    public void initFuntionView() throws Resources.NotFoundException {
        MusicControlItem musicControlItem = (MusicControlItem) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getContainer(), R.id.qmi);
        this.controlButton = musicControlItem;
        if (musicControlItem != null) {
            Drawable drawable = getContext().getResources().getDrawable(R.drawable.__res_0x7f086e09);
            Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
            musicControlItem.LIZ(drawable, "调音");
        }
        MusicControlItem musicControlItem2 = this.controlButton;
        if (musicControlItem2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(musicControlItem2, new ACListenerS52S0100000_15(this, 8));
        }
    }

    @Override // com.bytedance.android.live.soloktv.controller.AbsMultiSingActionHandler, com.bytedance.android.live.soloktv.controller.MultiActionHandler
    public void handle(AbstractC653120Pcp action) {
        TuningPanelDialog tuningPanelDialog;
        FragmentManager supportFragmentManager;
        DialogFragment dialogFragment;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C652240PbP) {
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.activityContext);
            if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("TuningPanelDialog");
                InterfaceC650530PWu interfaceC650530PWu = null;
                if ((fragmentFindFragmentByTag instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
                    dialogFragment.dismissAllowingStateLoss();
                }
                if (supportFragmentManager.findFragmentByTag("TuningPanelDialog") == null) {
                    SoloKtvTuningDataContext soloKtvTuningDataContextLIZ = SoloKtvTuningDataContext.Companion.LIZ();
                    if (soloKtvTuningDataContextLIZ != null) {
                        interfaceC650530PWu = soloKtvTuningDataContextLIZ.b;
                    }
                    C0PYM c0pym = TuningPanelDialog.Companion;
                    C652020Pb3 c652020Pb3 = new C652020Pb3(false, new InterfaceC652080Pb9() { // from class: X.0PbO
                        @Override // X.InterfaceC652080Pb9
                        public final void LIZ(LifecycleOwner owner, AObjectS153S0100000_15 observer) {
                            Intrinsics.checkNotNullParameter(owner, "owner");
                            Intrinsics.checkNotNullParameter(observer, "observer");
                        }

                        @Override // X.InterfaceC652080Pb9
                        public final void LIZIZ(long j) {
                        }

                        @Override // X.InterfaceC652080Pb9
                        public final void LIZLLL(C291400BNn tuningButtonData, boolean z) {
                            Intrinsics.checkNotNullParameter(tuningButtonData, "tuningButtonData");
                        }

                        @Override // X.InterfaceC652080Pb9
                        public final void clearData() {
                        }

                        public static boolean LJFF() {
                            MutableLiveData<Boolean> mutableLiveData;
                            Boolean value;
                            C653580PdZ.G.getClass();
                            SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
                            if (soloKtvRecordManager != null && (mutableLiveData = soloKtvRecordManager.LJIJ) != null && (value = mutableLiveData.getValue()) != null) {
                                return value.booleanValue();
                            }
                            return false;
                        }

                        @Override // X.InterfaceC652080Pb9
                        public final void LIZJ() {
                            MusicPanel value;
                            int i;
                            int i2;
                            C652510Pbq c652510Pbq = C653580PdZ.G;
                            c652510Pbq.getClass();
                            InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
                            if (interfaceC1162704ZyAl1 != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
                                long jLJIILIIL = value.getMusic().LJIILIIL();
                                String strLJIJJ = value.getMusic().LJIJJ();
                                String str = "";
                                if (strLJIJJ == null) {
                                    strLJIJJ = "";
                                }
                                String str2 = C652510Pbq.LIZ().l;
                                if (str2 != null) {
                                    str = str2;
                                }
                                int maxVoiceVolume = C668970Q5s.LJJIJL().getMaxVoiceVolume() / 100;
                                c652510Pbq.getClass();
                                SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
                                if (soloKtvRecordManager != null) {
                                    i = soloKtvRecordManager.LJIJI;
                                } else {
                                    i = 0;
                                }
                                int i3 = i / maxVoiceVolume;
                                SoloKtvRecordManager soloKtvRecordManager2 = C652510Pbq.LIZ().n;
                                if (soloKtvRecordManager2 != null) {
                                    i2 = soloKtvRecordManager2.LJIJJ;
                                } else {
                                    i2 = 0;
                                }
                                C652710PcA.LJJJJJL(jLJIILIIL, strLJIJJ, str, "solo_ktv", i3, i2, Integer.valueOf(LJFF() ? 1 : 0), null, 128);
                            }
                        }

                        @Override // X.InterfaceC652080Pb9
                        public final void LJ(int[] array) {
                            MusicPanel value;
                            int i;
                            int i2;
                            Intrinsics.checkNotNullParameter(array, "array");
                            C652510Pbq c652510Pbq = C653580PdZ.G;
                            c652510Pbq.getClass();
                            InterfaceC1162704Zy<MusicPanel> interfaceC1162704ZyAl1 = C652510Pbq.LIZ().al1();
                            if (interfaceC1162704ZyAl1 != null && (value = interfaceC1162704ZyAl1.getValue()) != null) {
                                long jLJIILIIL = value.getMusic().LJIILIIL();
                                String strLJIJJ = value.getMusic().LJIJJ();
                                String str = "";
                                if (strLJIJJ == null) {
                                    strLJIJJ = "";
                                }
                                String str2 = C652510Pbq.LIZ().l;
                                if (str2 != null) {
                                    str = str2;
                                }
                                int maxVoiceVolume = C668970Q5s.LJJIJL().getMaxVoiceVolume() / 100;
                                c652510Pbq.getClass();
                                SoloKtvRecordManager soloKtvRecordManager = C652510Pbq.LIZ().n;
                                if (soloKtvRecordManager != null) {
                                    i = soloKtvRecordManager.LJIJI;
                                } else {
                                    i = 0;
                                }
                                int i3 = i / maxVoiceVolume;
                                SoloKtvRecordManager soloKtvRecordManager2 = C652510Pbq.LIZ().n;
                                if (soloKtvRecordManager2 != null) {
                                    i2 = soloKtvRecordManager2.LJIJJ;
                                } else {
                                    i2 = 0;
                                }
                                C652710PcA.LJJJJL(jLJIILIIL, strLJIJJ, str, "solo_ktv", i3, i2, Integer.valueOf(LJFF() ? 1 : 0), null, 128);
                            }
                        }
                    }, new SoloKtvTuningButtonOuterCallback(), new C658310PlC(interfaceC650530PWu), null, new ALambdaS899S0100000_15(interfaceC650530PWu, 321), null, interfaceC650530PWu, null, true, 1422);
                    c0pym.getClass();
                    TuningPanelDialog tuningPanelDialog2 = new TuningPanelDialog(c652020Pb3);
                    this.tuningPanelDialog = tuningPanelDialog2;
                    tuningPanelDialog2.show(supportFragmentManager, "TuningPanelDialog");
                    return;
                }
                return;
            }
            return;
        }
        if (!(action instanceof C652600Pbz) || (tuningPanelDialog = this.tuningPanelDialog) == null) {
            return;
        }
        tuningPanelDialog.dismissAllowingStateLoss();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdjustActionHandler(Context context, LifecycleOwner owner, ViewGroup container) {
        super(owner, container);
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(container, "container");
        this.activityContext = context;
    }
}
