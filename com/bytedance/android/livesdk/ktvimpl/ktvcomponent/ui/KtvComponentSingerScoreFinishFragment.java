package com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui;

import X.C0PWP;
import X.C1621630sBy;
import X.C1631590sS2;
import X.C269790Ab0;
import X.C269950AbG;
import X.C270760AcZ;
import X.C274780Aj3;
import X.C648360POl;
import X.C650490PWq;
import Y.AActionS579S0100000_15;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS102S0100000_15;
import android.os.Bundle;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.ksong.base.view.AbsKSongScoreFinishFragment;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvComponentSingerScoreFinishFragment extends AbsKSongScoreFinishFragment {
    public static final C650490PWq Companion = new Object() { // from class: X.0PWq
    };
    public int curTotalScore;
    public DataCenter dataCenter;
    public boolean hasNext = true;
    public int totalScore;

    @Override // com.bytedance.android.livesdk.ktvimpl.ksong.base.view.AbsKSongScoreFinishFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/livesdk/ktvimpl/ktvcomponent/ui/KtvComponentSingerScoreFinishFragment";
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ksong.base.view.AbsKSongScoreFinishFragment, com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "KtvComponentSingerScoreFinishFragment";
    }

    @Override // androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        super.dismissAllowingStateLoss();
    }

    public final DataCenter getDataCenter() {
        return this.dataCenter;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ksong.base.view.AbsKSongScoreFinishFragment
    public float getScore() {
        int i = this.totalScore;
        if (i != 0) {
            return this.curTotalScore / i;
        }
        return 0.0f;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ksong.base.view.AbsKSongScoreFinishFragment
    public Disposable getDisposable() {
        Disposable disposableSubscribe = C1631590sS2.LIZLLL(1L, TimeUnit.SECONDS).take(10L).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS890S0100000_6(this, 588), 243), new AConsumerS102S0100000_15((Function1) AFLambdaS356S0000000_4.get$arr$(101), 243), new AActionS579S0100000_15(this, 6));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        return disposableSubscribe;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ksong.base.view.AbsKSongScoreFinishFragment
    public void initViews() {
        boolean z;
        TextView ktvFinishTv = getKtvFinishTv();
        if (ktvFinishTv != null) {
            ktvFinishTv.setVisibility(0);
        }
        int i = C648360POl.g;
        C648360POl c648360POlLIZ = C269790Ab0.LIZ();
        if (c648360POlLIZ != null && CollectionsKt___CollectionsKt.getOrNull(c648360POlLIZ.fl1(), 1) != null) {
            z = true;
        } else {
            z = false;
        }
        this.hasNext = z;
        if (z) {
            TextView ktvFinishTv2 = getKtvFinishTv();
            if (ktvFinishTv2 != null) {
                ktvFinishTv2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119e7f, 10));
            }
            TextView ktvFinishTv3 = getKtvFinishTv();
            if (ktvFinishTv3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ktvFinishTv3, new ACListenerS40S0100000_2(this, 795));
            }
        } else {
            TextView ktvFinishTv4 = getKtvFinishTv();
            if (ktvFinishTv4 != null) {
                ktvFinishTv4.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119e48, 10));
            }
            TextView ktvFinishTv5 = getKtvFinishTv();
            if (ktvFinishTv5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(ktvFinishTv5, new ACListenerS40S0100000_2(this, 796));
            }
        }
        super.initViews();
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.dataCenter = dataCenter;
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ksong.base.view.AbsKSongScoreFinishFragment, com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.curTotalScore = arguments.getInt("ARG_CUR_TOTAL_SCORE");
            this.totalScore = arguments.getInt("ARG_TOTAL_SCORE");
        }
    }

    @Override // com.bytedance.android.livesdk.ktvimpl.ksong.base.view.AbsKSongScoreFinishFragment
    public void logLevel(String str) {
        long jLJIILIIL;
        String upperCase;
        KtvMusic music;
        KtvContext.L1.getClass();
        MusicPanel musicPanelLIZ = C269950AbG.LIZ(C0PWP.LJI());
        if (musicPanelLIZ != null && (music = musicPanelLIZ.getMusic()) != null) {
            jLJIILIIL = music.LJIILIIL();
        } else {
            jLJIILIIL = 0;
        }
        if (str != null) {
            upperCase = str.toUpperCase();
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        } else {
            upperCase = "";
        }
        String liveType = C270760AcZ.LJ(this.dataCenter);
        String roomType = C270760AcZ.LIZ(this.dataCenter);
        Intrinsics.checkNotNullParameter(liveType, "liveType");
        Intrinsics.checkNotNullParameter(roomType, "roomType");
        HashMap map = new HashMap(4);
        map.put("ksong_id", String.valueOf(jLJIILIIL));
        map.put("live_type", liveType);
        map.put("room_type", roomType);
        map.put("score_level", upperCase);
        MiddlewareLiveLogger.inst().sendLog("anchor_ksong_score_level", map, IRoom.class, C274780Aj3.class);
    }

    @JvmStatic
    public static final AbsKSongScoreFinishFragment newInstance(int i, int i2, DataCenter dataCenter) {
        Companion.getClass();
        KtvComponentSingerScoreFinishFragment ktvComponentSingerScoreFinishFragment = new KtvComponentSingerScoreFinishFragment();
        ktvComponentSingerScoreFinishFragment.setDataCenter(dataCenter);
        Bundle bundle = new Bundle();
        bundle.putInt("ARG_CUR_TOTAL_SCORE", i);
        bundle.putInt("ARG_TOTAL_SCORE", i2);
        ktvComponentSingerScoreFinishFragment.setArguments(bundle);
        return ktvComponentSingerScoreFinishFragment;
    }
}
