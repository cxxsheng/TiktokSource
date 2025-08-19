package com.bytedance.android.live.revlink.impl.audience;

import X.C20870516ey;
import X.C20870616ez;
import X.C20877916gA;
import X.C20881016gf;
import X.C20881116gg;
import X.C20881316gi;
import X.C20899316jc;
import X.C20951916s6;
import X.C21223317um;
import X.C658270Pl8;
import X.C906450ZaS;
import X.C907440Zc3;
import X.InterfaceC20886316hW;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class EnterRoomFirstSeiChecker {
    public final InterfaceC20896516jA LIZ;
    public final InterfaceC20901816k1 LIZIZ;
    public C20881016gf LIZJ;
    public Disposable LIZLLL;
    public Disposable LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MismatchError {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MismatchError[] $VALUES;
        public static final MismatchError SeiEmptyButRoomMulti;
        public static final MismatchError SeiEmptyButRoomPk;
        public static final MismatchError SeiMultiButRoomEmpty;
        public static final MismatchError SeiMultiButRoomPk;
        public static final MismatchError SeiPkButRoomEmpty;
        public static final MismatchError SeiPkButRoomMulti;
        public final int code;
        public final String msg;
        public final int scene;

        public static EnumEntries<MismatchError> getEntries() {
            return $ENTRIES;
        }

        public final int getCode() {
            return this.code;
        }

        public final String getMsg() {
            return this.msg;
        }

        public final int getScene() {
            return this.scene;
        }

        public static MismatchError[] values() {
            return (MismatchError[]) $VALUES.clone();
        }

        static {
            MismatchError mismatchError = new MismatchError("SeiPkButRoomMulti", 0, 1, 1007, "sei=pk,room=multi");
            SeiPkButRoomMulti = mismatchError;
            MismatchError mismatchError2 = new MismatchError("SeiPkButRoomEmpty", 1, 1, 1000, "sei=pk,room=empty");
            SeiPkButRoomEmpty = mismatchError2;
            MismatchError mismatchError3 = new MismatchError("SeiMultiButRoomPk", 2, 7, 7001, "sei=multi,room=pk");
            SeiMultiButRoomPk = mismatchError3;
            MismatchError mismatchError4 = new MismatchError("SeiMultiButRoomEmpty", 3, 7, 7000, "sei=multi,room=empty");
            SeiMultiButRoomEmpty = mismatchError4;
            MismatchError mismatchError5 = new MismatchError("SeiEmptyButRoomPk", 4, 1, 10001, "sei=empty,room=pk");
            SeiEmptyButRoomPk = mismatchError5;
            MismatchError mismatchError6 = new MismatchError("SeiEmptyButRoomMulti", 5, 7, 10007, "sei=empty,room=multi");
            SeiEmptyButRoomMulti = mismatchError6;
            MismatchError[] mismatchErrorArr = {mismatchError, mismatchError2, mismatchError3, mismatchError4, mismatchError5, mismatchError6};
            $VALUES = mismatchErrorArr;
            $ENTRIES = EnumEntriesKt.enumEntries(mismatchErrorArr);
        }

        public static MismatchError valueOf(String str) {
            return (MismatchError) Enum.valueOf(MismatchError.class, str);
        }

        public MismatchError(String str, int i, int i2, int i3, String str2) {
            this.scene = i2;
            this.code = i3;
            this.msg = str2;
        }
    }

    public static InterfaceC20886316hW LJ() {
        return (InterfaceC20886316hW) C658270Pl8.LIZ(InterfaceC20886316hW.class);
    }

    public final C20881116gg LIZLLL() {
        String value;
        String str;
        NextLiveData<String> nextLiveDataAr;
        InterfaceC20896516jA interfaceC20896516jA = this.LIZ;
        String str2 = "";
        if (interfaceC20896516jA == null || (nextLiveDataAr = interfaceC20896516jA.Ar()) == null || (value = nextLiveDataAr.getValue()) == null) {
            value = "";
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) value, (CharSequence) "app_data", false, 2, (Object) null)) {
            return new C20881116gg(value, false);
        }
        long jLIZIZ = C20951916s6.LIZ.LIZIZ();
        C906450ZaS c906450ZaSBw0 = LJ().bw0();
        if (c906450ZaSBw0 != null && (str = c906450ZaSBw0.LIZIZ) != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "app_data", false, 2, (Object) null) && System.currentTimeMillis() - C907440Zc3.LIZ(c906450ZaSBw0) < jLIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("use player sei, inner=");
            sb.append(value);
            sb.append(" player=");
            sb.append(c906450ZaSBw0.LIZIZ);
            C21223317um.LIZLLL("ttlive_revlink_sei", StringBuilderCache.release(sb));
            String str3 = c906450ZaSBw0.LIZIZ;
            if (str3 != null) {
                str2 = str3;
            }
            return new C20881116gg(str2, true);
        }
        return new C20881116gg(value, false);
    }

    public final void LIZJ(C20870516ey c20870516ey) {
        C21223317um.LIZLLL("ttlive_revlink_sei", "start empty sei delay check");
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        Observable<Long> observableTimer = Observable.timer(1000, TimeUnit.MILLISECONDS, schedulerComputation);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        this.LJ = observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(this, c20870516ey, 72), 748));
    }

    public final void LJFF(C20881016gf c20881016gf) {
        C20877916gA c20877916gAG1;
        JSONObject jSONObject = new JSONObject();
        if (c20881016gf.LIZJ) {
            jSONObject.put("is_fallback_sei", true);
        }
        if (!c20881016gf.LIZLLL) {
            jSONObject.put("player_first_frame", false);
        }
        if (!c20881016gf.LJ) {
            jSONObject.put("player_is_playing", false);
        }
        MismatchError mismatchError = c20881016gf.LIZ;
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZIZ;
        if (interfaceC20901816k1 != null && (c20877916gAG1 = interfaceC20901816k1.G1()) != null) {
            int scene = mismatchError.getScene();
            int code = mismatchError.getCode();
            String errorMsg = mismatchError.getMsg();
            String firstSei = c20881016gf.LIZIZ;
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            Intrinsics.checkNotNullParameter(firstSei, "firstSei");
            JSONObject jSONObject2 = new JSONObject();
            C20881316gi.LJ(jSONObject2, "extras", jSONObject);
            C20881316gi.LIZLLL(jSONObject2, "first_sei", firstSei);
            C20877916gA.LJIIZILJ(c20877916gAG1, "enter_room_link_info_mismatch_sei", jSONObject2, scene, code, errorMsg, 32);
            C20899316jc c20899316jcLJIILIIL = c20877916gAG1.LJIILIIL();
            if (c20899316jcLJIILIIL != null) {
                C20899316jc.LJI(c20899316jcLJIILIIL, "enter_room_link_info_mismatch_sei", code, errorMsg, scene, 0, null, null, null, ReportExperiment.MASK_REPORT);
            }
        }
    }

    public final void LIZ(C20870516ey c20870516ey) {
        if (c20870516ey == null) {
            return;
        }
        C20881116gg c20881116ggLIZLLL = LIZLLL();
        if (StringsKt__StringsKt.contains$default((CharSequence) c20881116ggLIZLLL.LIZ, (CharSequence) "app_data", false, 2, (Object) null)) {
            if (StringsKt__StringsKt.contains$default((CharSequence) c20881116ggLIZLLL.LIZ, (CharSequence) "\\\"ver\\\":2,", false, 2, (Object) null) && c20870516ey.LIZJ == null) {
                if (c20870516ey.LIZLLL != null) {
                    LIZIZ(MismatchError.SeiPkButRoomMulti, c20881116ggLIZLLL);
                    return;
                }
                Map<String, Long> map = c20870516ey.LIZ;
                if (map != null && !map.containsKey(ProfileManager.VERSION)) {
                    LIZIZ(MismatchError.SeiPkButRoomEmpty, c20881116ggLIZLLL);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pkInfo null but linkerMap pk ");
                sb.append(c20870516ey);
                C21223317um.LIZJ(4, "ttlive_revlink_sei", StringBuilderCache.release(sb), null);
                return;
            }
            if (!StringsKt__StringsKt.contains$default((CharSequence) c20881116ggLIZLLL.LIZ, (CharSequence) "\\\"ver\\\":6", false, 2, (Object) null) || c20870516ey.LIZLLL != null) {
                return;
            }
            if (c20870516ey.LIZJ != null) {
                LIZIZ(MismatchError.SeiMultiButRoomPk, c20881116ggLIZLLL);
                return;
            } else {
                LIZIZ(MismatchError.SeiMultiButRoomEmpty, c20881116ggLIZLLL);
                return;
            }
        }
        C20870616ez c20870616ez = c20870516ey.LIZJ;
        if (c20870616ez != null || c20870516ey.LIZLLL != null) {
            if (c20870616ez != null) {
                if (c20881116ggLIZLLL.LIZ.length() == 0) {
                    LIZJ(c20870516ey);
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sei invalid but room pk ");
                sb2.append(c20870516ey);
                sb2.append(' ');
                sb2.append(c20881116ggLIZLLL);
                C21223317um.LJ("ttlive_revlink_sei", StringBuilderCache.release(sb2), null);
                return;
            }
            if (c20870516ey.LIZLLL == null) {
                return;
            }
            if (c20881116ggLIZLLL.LIZ.length() == 0) {
                LIZJ(c20870516ey);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("sei invalid but room multi ");
            sb3.append(c20870516ey);
            sb3.append(' ');
            sb3.append(c20881116ggLIZLLL);
            C21223317um.LJ("ttlive_revlink_sei", StringBuilderCache.release(sb3), null);
        }
    }

    public EnterRoomFirstSeiChecker(InterfaceC20896516jA interfaceC20896516jA, InterfaceC20901816k1 interfaceC20901816k1) {
        this.LIZ = interfaceC20896516jA;
        this.LIZIZ = interfaceC20901816k1;
    }

    public final void LIZIZ(MismatchError mismatchError, C20881116gg c20881116gg) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start delay check for ");
        sb.append(mismatchError);
        C21223317um.LIZLLL("ttlive_revlink_sei", StringBuilderCache.release(sb));
        this.LIZJ = new C20881016gf(mismatchError, c20881116gg.LIZ, c20881116gg.LIZIZ, LJ().getHasFirstFrame(), LJ().isPlaying());
        long j = ReportExperiment.REPORT_RANDOM_MAX;
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        Observable<Long> observableTimer = Observable.timer(j, TimeUnit.MILLISECONDS, schedulerComputation);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
        Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
        this.LIZLLL = observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 416), 747));
    }
}
