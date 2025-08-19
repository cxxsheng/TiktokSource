package X;

import com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.closefriends.api.model.IMomentUser;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.camera.ExchangeLocationModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishExtra;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishState;
import com.ss.android.ugc.aweme.services.social.closefriends.NowCameraRatio;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w90, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1773550w90 implements IMomentPublishModel {
    public long LIZIZ;
    public long LIZJ;
    public List<String> LJI;
    public boolean LJIIL;
    public long LJIILIIL;
    public int LJIILJJIL;
    public int LJIILLIIL;
    public String LJIIZILJ;
    public String LJIJ;
    public MomentPublishExtra LJIJI;
    public List<String> LJIJJ;
    public int LJIJJLI;
    public boolean LJJ;
    public boolean LJJIFFI;
    public ExchangeLocationModel LJJII;
    public String LJJIIJ;
    public String LIZ = "";
    public int LIZLLL = -1;
    public String LJ = "shoot";
    public String LJFF = "";
    public String LJII = "";
    public Integer LJIIIIZZ = -1;
    public Integer LJIIIZ = -1;
    public final NowCameraFacing LJIIJ = NowCameraFacing.Rear;
    public final MomentPublishState LJIIJJI = MomentPublishState.IDLE;
    public int LJIILL = C1772470w7G.LJ;
    public String LJIL = "";
    public float LJJI = 1.0f;
    public final long LJJIII = -1;

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getCoverFilePathSecondary() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getFilePathSecondary() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final FilterBean getFilterBean() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getFilterList() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getNotesMomentText() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int getNotesTimeliness() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final List<IMomentUser> getPartSeeUserList() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final NowCameraRatio getRatio() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int getType() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int getVideoTypeSecondary() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final Boolean isCalendarRecheck() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final boolean isIdleOrFailed() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int isPainted() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final boolean isPublishRunning() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final boolean isValid() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void moveToState(MomentPublishState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getActivityExtraJson() {
        return this.LJIJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getActivityVideoType() {
        return this.LJIIZILJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getBeautifyId() {
        return this.LJIL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final NowCameraFacing getCameraFacing() {
        return this.LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final Integer getCanvasHeight() {
        return this.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final Integer getCanvasWidth() {
        return this.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getCoverFilePath() {
        return this.LJII;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final long getCreateTime() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final boolean getEnableFlash() {
        return this.LJJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final ExchangeLocationModel getExchangeLocationModel() {
        return this.LJJII;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final List<String> getExtraUploadFrames() {
        return this.LJI;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final List<String> getExtraUploadText() {
        return this.LJIJJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getFilePath() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getNotesMomentAudioWave() {
        return this.LJJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int getPermissionType() {
        return this.LJIILL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final long getPublishCalendarTime() {
        return this.LJJIII;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final MomentPublishExtra getPublishExtra() {
        return this.LJIJI;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getPublishId() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int getRetakeCount() {
        return this.LJIJJLI;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getSourceType() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final MomentPublishState getState() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final long getTaskCommitTime() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final long getUpdateTime() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int getVideoDuration() {
        return this.LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int getVideoType() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final float getZoom() {
        return this.LJJI;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final boolean isDraft() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final boolean isMainMode() {
        return this.LJJIFFI;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int isTextAdded() {
        return this.LJIILLIIL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getContentSource() {
        if (Intrinsics.areEqual(this.LJ, "upload")) {
            return "upload";
        }
        return "shoot";
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getContentType() {
        if (Intrinsics.areEqual(this.LJ, "voice")) {
            return "voice";
        }
        if (this.LIZLLL == 0) {
            return UGCMonitor.TYPE_VIDEO;
        }
        return "multi_photo";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0011 A[ORIG_RETURN, RETURN] */
    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getMomentType() {
        /*
            r3 = this;
            int r0 = r3.LIZLLL
            if (r0 != 0) goto L8
            java.lang.String r0 = "video"
            return r0
        L8:
            java.lang.String r2 = r3.LJ
            int r0 = r2.hashCode()
            switch(r0) {
                case -838595071: goto L42;
                case 3556653: goto L39;
                case 105008833: goto L30;
                case 109413407: goto L27;
                case 112386354: goto L1d;
                case 156056808: goto L14;
                default: goto L11;
            }
        L11:
            java.lang.String r1 = ""
        L13:
            return r1
        L14:
            java.lang.String r1 = "Graffiti"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L13
            goto L11
        L1d:
            java.lang.String r1 = "voice"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L13
            goto L11
        L27:
            java.lang.String r0 = "shoot"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L4c
            goto L11
        L30:
            java.lang.String r1 = "notes"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L13
            goto L11
        L39:
            java.lang.String r1 = "text"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L13
            goto L11
        L42:
            java.lang.String r0 = "upload"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L4c
            goto L11
        L4c:
            java.lang.String r1 = "photo"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1773550w90.getMomentType():java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setEnableFlash(boolean z) {
        this.LJJ = z;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setExchangeLocationModel(ExchangeLocationModel exchangeLocationModel) {
        this.LJJII = exchangeLocationModel;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setIsDraft(boolean z) {
        this.LJIIL = z;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setNotesMomentAudioWave(String str) {
        this.LJJIIJ = str;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setPermission(int i) {
        this.LJIILL = i;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setTaskCommitTime(long j) {
        this.LJIILIIL = j;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setUpdateTime(long j) {
        this.LIZJ = j;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setVideoDuration(int i) {
        this.LJIILJJIL = i;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setZoom(float f) {
        this.LJJI = f;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void updateRetakeCount(int i) {
        this.LJIJJLI = i;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setBeautifyId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJIL = str;
    }
}
