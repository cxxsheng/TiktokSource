package com.bytedance.android.live.platformplayer.layout;

import X.C0ZP4;
import X.C0ZP5;
import X.C903220ZOr;
import X.C903270ZOw;
import android.content.Context;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePlayerLayoutContext {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public C0ZP4 LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public IRoom LJIIJJI;
    public DataCenter LJIIL;
    public LiveMode LJIILIIL;
    public IBaseStreamUrl LJIILJJIL;
    public ILivePlayerClient LJIILL;
    public int LJIILLIIL;
    public Function1<? super LivePlayerEvent, Unit> LJIIZILJ;
    public Function0<ExtraLayoutData> LJIJ;
    public Function0<ExtraLayoutData> LJIJI;
    public Context LJIJJ;
    public ILivePlayerPosition LJIJJLI;
    public C903220ZOr LJIL;
    public C903270ZOw LJJ;

    public LivePlayerLayoutContext() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LivePlayerLayoutContext)) {
            return false;
        }
        LivePlayerLayoutContext livePlayerLayoutContext = (LivePlayerLayoutContext) obj;
        return this.LIZ == livePlayerLayoutContext.LIZ && this.LIZIZ == livePlayerLayoutContext.LIZIZ && this.LIZJ == livePlayerLayoutContext.LIZJ && this.LIZLLL == livePlayerLayoutContext.LIZLLL && this.LJ == livePlayerLayoutContext.LJ && this.LJFF == livePlayerLayoutContext.LJFF && this.LJI == livePlayerLayoutContext.LJI && this.LJII == livePlayerLayoutContext.LJII && Intrinsics.areEqual(this.LJIIIIZZ, livePlayerLayoutContext.LJIIIIZZ) && this.LJIIIZ == livePlayerLayoutContext.LJIIIZ && this.LJIIJ == livePlayerLayoutContext.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, livePlayerLayoutContext.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, livePlayerLayoutContext.LJIIL) && this.LJIILIIL == livePlayerLayoutContext.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, livePlayerLayoutContext.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, livePlayerLayoutContext.LJIILL) && this.LJIILLIIL == livePlayerLayoutContext.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, livePlayerLayoutContext.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, livePlayerLayoutContext.LJIJ) && Intrinsics.areEqual(this.LJIJI, livePlayerLayoutContext.LJIJI) && Intrinsics.areEqual(this.LJIJJ, livePlayerLayoutContext.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, livePlayerLayoutContext.LJIJJLI) && Intrinsics.areEqual(this.LJIL, livePlayerLayoutContext.LJIL) && Intrinsics.areEqual(this.LJJ, livePlayerLayoutContext.LJJ);
    }

    public final int hashCode() {
        int iHashCode = (((((((((((((((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31;
        IRoom iRoom = this.LJIIJJI;
        int iHashCode2 = (iHashCode + (iRoom == null ? 0 : iRoom.hashCode())) * 31;
        DataCenter dataCenter = this.LJIIL;
        int iHashCode3 = (((iHashCode2 + (dataCenter == null ? 0 : dataCenter.hashCode())) * 31) + this.LJIILIIL.hashCode()) * 31;
        IBaseStreamUrl iBaseStreamUrl = this.LJIILJJIL;
        int iHashCode4 = (iHashCode3 + (iBaseStreamUrl == null ? 0 : iBaseStreamUrl.hashCode())) * 31;
        ILivePlayerClient iLivePlayerClient = this.LJIILL;
        int iHashCode5 = (((iHashCode4 + (iLivePlayerClient == null ? 0 : iLivePlayerClient.hashCode())) * 31) + this.LJIILLIIL) * 31;
        Function1<? super LivePlayerEvent, Unit> function1 = this.LJIIZILJ;
        int iHashCode6 = (iHashCode5 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0<ExtraLayoutData> function0 = this.LJIJ;
        int iHashCode7 = (iHashCode6 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0<ExtraLayoutData> function02 = this.LJIJI;
        int iHashCode8 = (iHashCode7 + (function02 == null ? 0 : function02.hashCode())) * 31;
        Context context = this.LJIJJ;
        int iHashCode9 = (iHashCode8 + (context == null ? 0 : context.hashCode())) * 31;
        ILivePlayerPosition iLivePlayerPosition = this.LJIJJLI;
        int iHashCode10 = (iHashCode9 + (iLivePlayerPosition == null ? 0 : iLivePlayerPosition.hashCode())) * 31;
        C903220ZOr c903220ZOr = this.LJIL;
        int iHashCode11 = (iHashCode10 + (c903220ZOr == null ? 0 : c903220ZOr.hashCode())) * 31;
        C903270ZOw c903270ZOw = this.LJJ;
        return iHashCode11 + (c903270ZOw != null ? c903270ZOw.hashCode() : 0);
    }

    public final String toString() {
        return "LivePlayerLayoutContext(isPad=" + this.LIZ + ", isFoldScreen=" + this.LIZIZ + ", isFoldScreenFullType=" + this.LIZJ + ", isPortrait=" + this.LIZLLL + ", screenWidth=" + this.LJ + ", screenHeight=" + this.LJFF + ", videoWidth=" + this.LJI + ", videoHeight=" + this.LJII + ", useScene=" + this.LJIIIIZZ + ", containerWidth=" + this.LJIIIZ + ", containerHeight=" + this.LJIIJ + ", room=" + this.LJIIJJI + ", dataCenter=" + this.LJIIL + ", streamType=" + this.LJIILIIL + ", streamUrl=" + this.LJIILJJIL + ", playerClient=" + this.LJIILL + ", topViewHeightPx=" + this.LJIILLIIL + ", previewDataEvent=" + this.LJIIZILJ + ", extraPreviewLayoutDataFunc=" + this.LJIJ + ", extraInRoomLayoutDataFunc=" + this.LJIJI + ", activityContext=" + this.LJIJJ + ", previewPlayerPosition=" + this.LJIJJLI + ", bottomContainerSize=" + this.LJIL + ", translationAndScale=" + this.LJJ + ')';
    }

    public final Context getActivityContext() {
        return this.LJIJJ;
    }

    public final int getContainerHeight() {
        return this.LJIIJ;
    }

    public final int getContainerWidth() {
        return this.LJIIIZ;
    }

    public final DataCenter getDataCenter() {
        return this.LJIIL;
    }

    public final Function0<ExtraLayoutData> getExtraPreviewLayoutDataFunc() {
        return this.LJIJ;
    }

    public final ILivePlayerClient getPlayerClient() {
        return this.LJIILL;
    }

    public final Function1<LivePlayerEvent, Unit> getPreviewDataEvent() {
        return this.LJIIZILJ;
    }

    public final ILivePlayerPosition getPreviewPlayerPosition() {
        return this.LJIJJLI;
    }

    public final int getScreenHeight() {
        return this.LJFF;
    }

    public final int getScreenWidth() {
        return this.LJ;
    }

    public final LiveMode getStreamType() {
        return this.LJIILIIL;
    }

    public final int getTopViewHeightPx() {
        return this.LJIILLIIL;
    }

    public final C0ZP4 getUseScene() {
        return this.LJIIIIZZ;
    }

    public final int getVideoHeight() {
        return this.LJII;
    }

    public final int getVideoWidth() {
        return this.LJI;
    }

    public final boolean isFoldScreen() {
        return this.LIZIZ;
    }

    public final boolean isFoldScreenFullType() {
        return this.LIZJ;
    }

    public final boolean isPad() {
        return this.LIZ;
    }

    public final boolean isPortrait() {
        return this.LIZLLL;
    }

    public final void setActivityContext(Context context) {
        this.LJIJJ = context;
    }

    public final void setContainerHeight(int i) {
        this.LJIIJ = i;
    }

    public final void setContainerWidth(int i) {
        this.LJIIIZ = i;
    }

    public final void setDataCenter(DataCenter dataCenter) {
        this.LJIIL = dataCenter;
    }

    public final void setExtraPreviewLayoutDataFunc(Function0<ExtraLayoutData> function0) {
        this.LJIJ = function0;
    }

    public final void setFoldScreen(boolean z) {
        this.LIZIZ = z;
    }

    public final void setFoldScreenFullType(boolean z) {
        this.LIZJ = z;
    }

    public final void setPad(boolean z) {
        this.LIZ = z;
    }

    public final void setPlayerClient(ILivePlayerClient iLivePlayerClient) {
        this.LJIILL = iLivePlayerClient;
    }

    public final void setPortrait(boolean z) {
        this.LIZLLL = z;
    }

    public final void setPreviewDataEvent(Function1<? super LivePlayerEvent, Unit> function1) {
        this.LJIIZILJ = function1;
    }

    public final void setPreviewPlayerPosition(ILivePlayerPosition iLivePlayerPosition) {
        this.LJIJJLI = iLivePlayerPosition;
    }

    public final void setScreenHeight(int i) {
        this.LJFF = i;
    }

    public final void setScreenWidth(int i) {
        this.LJ = i;
    }

    public final void setTopViewHeightPx(int i) {
        this.LJIILLIIL = i;
    }

    public final void setVideoHeight(int i) {
        this.LJII = i;
    }

    public final void setVideoWidth(int i) {
        this.LJI = i;
    }

    public final void setStreamType(LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "<set-?>");
        this.LJIILIIL = liveMode;
    }

    public final void setUseScene(C0ZP4 c0zp4) {
        Intrinsics.checkNotNullParameter(c0zp4, "<set-?>");
        this.LJIIIIZZ = c0zp4;
    }

    public LivePlayerLayoutContext(Object obj) {
        C0ZP5 useScene = C0ZP4.LIZ;
        LiveMode streamType = LiveMode.VIDEO;
        Intrinsics.checkNotNullParameter(useScene, "useScene");
        Intrinsics.checkNotNullParameter(streamType, "streamType");
        this.LIZ = false;
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LIZLLL = true;
        this.LJ = -1;
        this.LJFF = -1;
        this.LJI = -1;
        this.LJII = -1;
        this.LJIIIIZZ = useScene;
        this.LJIIIZ = -1;
        this.LJIIJ = -1;
        this.LJIIJJI = null;
        this.LJIIL = null;
        this.LJIILIIL = streamType;
        this.LJIILJJIL = null;
        this.LJIILL = null;
        this.LJIILLIIL = -1;
        this.LJIIZILJ = null;
        this.LJIJ = null;
        this.LJIJI = null;
        this.LJIJJ = null;
        this.LJIJJLI = null;
        this.LJIL = null;
        this.LJJ = null;
    }
}
