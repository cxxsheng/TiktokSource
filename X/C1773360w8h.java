package X;

import android.app.Activity;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.shortvideo.net.NetUtils;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.FileUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w8h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1773360w8h implements InterfaceC542940LAz {
    public final IMomentPublishModel LIZ;
    public final C2007607mx LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public int LJFF;
    public boolean LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public Function4<? super Integer, ? super InterfaceC1404450mXg, ? super String, ? super String, Unit> LJIIJ;

    @Override // X.InterfaceC542940LAz
    public final void getTag() {
    }

    public final void LIZLLL() {
        if (this.LJFF > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("innerStart failed, already trigger: ");
            sb.append(this.LJFF);
            sb.append(", publishId=");
            sb.append(this.LIZ.getPublishId());
            String msg = StringBuilderCache.release(sb);
            Intrinsics.checkNotNullParameter(msg, "msg");
            C1795780wir.LIZ().getMonitorService().w("moment_camera", msg);
            return;
        }
        this.LIZLLL = false;
        LJI();
    }

    public final void LJI() {
        if (!this.LIZLLL && !this.LJI) {
            int i = this.LIZJ;
            if (i >= this.LIZIZ.LIZ) {
                LIZJ("retry_limit");
                return;
            }
            this.LIZJ = i + 1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start times: ");
            sb.append(this.LIZJ);
            LJ(StringBuilderCache.release(sb));
            Activity activityLIZ = C1795780wir.LIZ().LJI().LIZ();
            if (C1795780wir.LIZ().getPublishService().LIZIZ(activityLIZ)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("realStart fail as REASON_EMPTY_ACTIVITY_STACK, activity = ");
                sb2.append(activityLIZ);
                LJ(StringBuilderCache.release(sb2));
                LIZJ("empty_activity_stack");
                return;
            }
            if (!NetUtils.LIZJ(CukaieManifest.LIZ())) {
                LIZJ("network");
                return;
            }
            String filePath = this.LIZ.getFilePath();
            if (filePath == null) {
                filePath = "";
            }
            if (!FileUtils.LIZJ(filePath)) {
                LIZJ("file_check");
                return;
            }
            C942780aX3 c942780aX3 = new C942780aX3();
            c942780aX3.LJ("publish_id", this.LIZ.getPublishId(), InterfaceC940690aTg.LIZ);
            C1771900w6L.LIZ("rd_moment_publish_start", c942780aX3.LIZ);
            LJ("commit to MomentPublishService");
            this.LJFF++;
            this.LJII = C1795780wir.LIZ().getPublishService().LIZ(activityLIZ, this.LIZ, this);
            return;
        }
        LJ("start failed, taskAlready cancel");
    }

    @Override // X.InterfaceC542940LAz
    public final void LIZIZ(C0LB5 model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // X.InterfaceC542940LAz
    public final void onStart(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("real publish task start ");
        sb.append(str);
        LJ(StringBuilderCache.release(sb));
    }

    public final void LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("final failed: ");
        sb.append(str);
        LJ(StringBuilderCache.release(sb));
        Function4<? super Integer, ? super InterfaceC1404450mXg, ? super String, ? super String, Unit> function4 = this.LJIIJ;
        if (function4 != null) {
            function4.invoke(0, null, str, null);
        }
        LJFF(str, false);
    }

    public final void LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publishId=");
        sb.append(this.LIZ.getPublishId());
        sb.append(", ");
        sb.append(str);
        C1771850w6G.LJIIIIZZ(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC542940LAz
    public final void LIZ(C0LB0 result) {
        C1773730w9I aweme;
        String strLIZ;
        boolean z;
        String str;
        String stage;
        String errorCode;
        C0LB2 c0lb2;
        Intrinsics.checkNotNullParameter(result, "result");
        this.LJFF--;
        InterfaceC1773400w8l interfaceC1773400w8l = null;
        if (result instanceof C0LB1) {
            aweme = ((C0LB1) result).LIZ.getAweme();
            strLIZ = ((C0LB1) result).LIZ.LIZ();
        } else {
            aweme = null;
            strLIZ = null;
        }
        long j = this.LJII;
        long jElapsedRealtime = 0;
        if (j != 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        }
        if (aweme != null) {
            z = true;
        } else {
            z = false;
        }
        C942780aX3 c942780aX3 = new C942780aX3();
        String publishId = this.LIZ.getPublishId();
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3.LJ("publish_id", publishId, c940680aTf);
        c942780aX3.LIZIZ(jElapsedRealtime, "duration");
        c942780aX3.LJFF("success", z);
        c942780aX3.LJ("content_type", this.LIZ.getContentType(), c940680aTf);
        c942780aX3.LJ("content_source", this.LIZ.getContentSource(), c940680aTf);
        if (!z) {
            if (!(result instanceof C0LB2) || (c0lb2 = (C0LB2) result) == null || (interfaceC1773400w8l = c0lb2.LIZ) == null || (stage = interfaceC1773400w8l.getStage()) == null) {
                stage = "";
            }
            c942780aX3.LJ("av_error_stage", stage, c940680aTf);
            if (interfaceC1773400w8l == null || (errorCode = interfaceC1773400w8l.getErrorCode()) == null) {
                errorCode = "";
            }
            c942780aX3.LIZLLL("av_error_code", errorCode);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentPublishService publish finish, ");
        sb.append(c942780aX3.LIZ);
        LJ(StringBuilderCache.release(sb));
        C1771900w6L.LIZ("rd_moment_publish_finish", c942780aX3.LIZ);
        if (aweme != null) {
            C942780aX3 c942780aX32 = new C942780aX3();
            c942780aX32.LJ("moment_type", this.LIZ.getMomentType(), c940680aTf);
            if (Intrinsics.areEqual(this.LIZ.getCanvasWidth(), this.LIZ.getCanvasHeight())) {
                str = "square";
            } else {
                str = "full";
            }
            c942780aX32.LJ("pic_frame", str, c940680aTf);
            C1771900w6L.LIZ("close_friends_moment_publish_success", c942780aX32.LIZ);
            Function4<? super Integer, ? super InterfaceC1404450mXg, ? super String, ? super String, Unit> function4 = this.LJIIJ;
            if (function4 != null) {
                function4.invoke(1, aweme, "", strLIZ);
            }
            LJFF("", true);
            return;
        }
        if (this.LIZJ >= this.LIZIZ.LIZ) {
            LIZJ("retry_limit");
        } else {
            LJI();
        }
    }

    public C1773360w8h(IMomentPublishModel momentPublishModel, C2007607mx config) {
        Intrinsics.checkNotNullParameter(momentPublishModel, "momentPublishModel");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = momentPublishModel;
        this.LIZIZ = config;
    }

    public final void LJFF(String str, boolean z) {
        long jElapsedRealtime;
        C942780aX3 c942780aX3 = new C942780aX3();
        String publishId = this.LIZ.getPublishId();
        C940680aTf c940680aTf = InterfaceC940690aTg.LIZ;
        c942780aX3.LJ("publish_id", publishId, c940680aTf);
        c942780aX3.LJFF("success", z);
        c942780aX3.LIZ(Math.max(this.LIZJ - 1, 0), "retry_count");
        long j = this.LJIIIZ;
        long jElapsedRealtime2 = 0;
        if (j == 0) {
            jElapsedRealtime = 0;
        } else {
            jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        }
        c942780aX3.LIZIZ(jElapsedRealtime, "duration");
        long j2 = this.LJIIIIZZ;
        if (j2 != 0) {
            jElapsedRealtime2 = SystemClock.elapsedRealtime() - j2;
        }
        c942780aX3.LIZIZ(jElapsedRealtime2, "duration_active");
        c942780aX3.LJFF("has_pause", this.LJ);
        c942780aX3.LJFF("is_draft", this.LIZ.isDraft());
        c942780aX3.LIZ(this.LIZ.getPermissionType(), "publish_permission");
        c942780aX3.LJ("content_type", this.LIZ.getContentType(), c940680aTf);
        c942780aX3.LJ("content_source", this.LIZ.getContentSource(), c940680aTf);
        if (!z) {
            c942780aX3.LIZLLL("fail_reason", str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publish task final finish, ");
        sb.append(c942780aX3.LIZ);
        LJ(StringBuilderCache.release(sb));
        C1771900w6L.LIZ("rd_moment_publish_task_finish", c942780aX3.LIZ);
    }
}
