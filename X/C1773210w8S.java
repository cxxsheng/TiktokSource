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
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0w8S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public class C1773210w8S implements IMomentPublishModel {
    public static final /* synthetic */ int LJJJ = 0;
    public long LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public List<String> LJIIIZ;
    public boolean LJIILLIIL;
    public long LJIIZILJ;
    public int LJIJ;
    public int LJIJI;
    public List<IMomentUser> LJIJJ;
    public int LJIJJLI;
    public int LJIL;
    public String LJJ;
    public String LJJI;
    public MomentPublishExtra LJJIFFI;
    public List<String> LJJII;
    public int LJJIII;
    public String LJJIIJ;
    public boolean LJJIIJZLJL;
    public float LJJIIZ;
    public boolean LJJIIZI;
    public FilterBean LJJIJ;
    public String LJJIJIIJI;
    public NowCameraRatio LJJIJIIJIL;
    public ExchangeLocationModel LJJIJIL;
    public int LJJIJL;
    public String LJJIJLIJ;
    public long LJJIL;
    public String LJJIZ;
    public String LIZ = "";
    public int LJ = -1;
    public int LJFF = -1;
    public String LJI = "shoot";
    public String LJII = "";
    public String LJIIIIZZ = "";
    public String LJIIJ = "";
    public String LJIIJJI = "";
    public Integer LJIIL = -1;
    public Integer LJIILIIL = -1;
    public NowCameraFacing LJIILJJIL = NowCameraFacing.Rear;
    public MomentPublishState LJIILL = MomentPublishState.IDLE;

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final Boolean isCalendarRecheck() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getActivityExtraJson() {
        return this.LJJI;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getActivityVideoType() {
        return this.LJJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getBeautifyId() {
        return this.LJJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final NowCameraFacing getCameraFacing() {
        return this.LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final Integer getCanvasHeight() {
        return this.LJIIL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final Integer getCanvasWidth() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getCoverFilePath() {
        return this.LJIIJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getCoverFilePathSecondary() {
        return this.LJIIJJI;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final long getCreateTime() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final boolean getEnableFlash() {
        return this.LJJIIJZLJL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final ExchangeLocationModel getExchangeLocationModel() {
        return this.LJJIJIL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final List<String> getExtraUploadFrames() {
        return this.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final List<String> getExtraUploadText() {
        return this.LJJII;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getFilePath() {
        return this.LJII;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getFilePathSecondary() {
        return this.LJIIIIZZ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final FilterBean getFilterBean() {
        return this.LJJIJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getFilterList() {
        return this.LJJIJIIJI;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getNotesMomentAudioWave() {
        return this.LJJIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getNotesMomentText() {
        return this.LJJIJLIJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int getNotesTimeliness() {
        return this.LJJIJL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final List<IMomentUser> getPartSeeUserList() {
        return this.LJIJJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int getPermissionType() {
        return this.LJIJI;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final long getPublishCalendarTime() {
        return this.LJJIL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final MomentPublishExtra getPublishExtra() {
        return this.LJJIFFI;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getPublishId() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final NowCameraRatio getRatio() {
        return this.LJJIJIIJIL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int getRetakeCount() {
        return this.LJJIII;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getSourceType() {
        return this.LJI;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final MomentPublishState getState() {
        return this.LJIILL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final long getTaskCommitTime() {
        return this.LJIIZILJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int getType() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final long getUpdateTime() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int getVideoDuration() {
        return this.LJIJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int getVideoType() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int getVideoTypeSecondary() {
        return this.LJFF;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final float getZoom() {
        return this.LJJIIZ;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final boolean isDraft() {
        return this.LJIILLIIL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final boolean isMainMode() {
        return this.LJJIIZI;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int isPainted() {
        return this.LJIJJLI;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final int isTextAdded() {
        return this.LJIL;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getContentSource() {
        if (Intrinsics.areEqual(this.LJI, "upload")) {
            return "upload";
        }
        return "shoot";
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public boolean isIdleOrFailed() {
        MomentPublishState momentPublishState = this.LJIILL;
        if (momentPublishState != MomentPublishState.IDLE && momentPublishState != MomentPublishState.FAIL) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public boolean isPublishRunning() {
        MomentPublishState momentPublishState = this.LJIILL;
        if (momentPublishState != MomentPublishState.RUNNING && momentPublishState != MomentPublishState.PENDING) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final String getContentType() {
        if (Intrinsics.areEqual(this.LJI, "voice")) {
            return "voice";
        }
        if (this.LJ == 0) {
            return UGCMonitor.TYPE_VIDEO;
        }
        return "multi_photo";
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final boolean isValid() {
        String str;
        boolean z = false;
        if (this.LIZ.length() == 0 || (str = this.LJII) == null || StringsKt__StringsKt.isBlank(str)) {
            z = true;
        }
        return !z;
    }

    public C1773210w8S() {
        int i = C1772470w7G.LIZ;
        this.LJIJI = C1772470w7G.LJ;
        this.LJJIIJ = "";
        this.LJJIIZ = 1.0f;
        this.LJJIL = -1L;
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
            int r0 = r3.LJ
            if (r0 != 0) goto L8
            java.lang.String r0 = "video"
            return r0
        L8:
            java.lang.String r2 = r3.LJI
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
        throw new UnsupportedOperationException("Method not decompiled: X.C1773210w8S.getMomentType():java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setEnableFlash(boolean z) {
        this.LJJIIJZLJL = z;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setExchangeLocationModel(ExchangeLocationModel exchangeLocationModel) {
        this.LJJIJIL = exchangeLocationModel;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setIsDraft(boolean z) {
        this.LJIILLIIL = z;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setNotesMomentAudioWave(String str) {
        this.LJJIZ = str;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setPermission(int i) {
        this.LJIJI = i;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setTaskCommitTime(long j) {
        this.LJIIZILJ = j;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setUpdateTime(long j) {
        this.LIZJ = j;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setVideoDuration(int i) {
        this.LJIJ = i;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setZoom(float f) {
        this.LJJIIZ = f;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void updateRetakeCount(int i) {
        this.LJJIII = i;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void moveToState(MomentPublishState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        this.LJIILL = newState;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel
    public final void setBeautifyId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LJJIIJ = str;
    }
}
