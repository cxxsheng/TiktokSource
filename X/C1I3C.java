package X;

import O.O;
import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.episode.DefinitionInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSWatermark;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSWatermarkIcon;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttvideoengine.model.VideoRef;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1I3C, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I3C {
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public long LJI;
    public String LJII;
    public List<DefinitionInfo> LJIIIIZZ;
    public VideoRef LJIIIZ;
    public String LJIIJ;
    public long LJIIJJI;
    public int LJIIL;
    public final VSWatermark LJIILJJIL;
    public int LJIILL;
    public String LJIILLIIL;
    public Episode LJIIZILJ;
    public String LIZ = "0";
    public C1I3S LJIILIIL = new C1I3S();

    public C1I3C() {
        VSWatermark vSWatermark = new VSWatermark();
        vSWatermark.position = -1L;
        ArrayList arrayList = new ArrayList();
        arrayList.add(LIZ());
        arrayList.add(LIZ());
        vSWatermark.vsWatermarkIcon = arrayList;
        this.LJIILJJIL = vSWatermark;
        this.LJIILL = 0;
        this.LJIILLIIL = "";
    }

    public static VSWatermarkIcon LIZ() {
        VSWatermarkIcon vSWatermarkIcon = new VSWatermarkIcon();
        IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
        ArrayList arrayList = new ArrayList();
        arrayList.add("");
        iImageModel.setUrls(arrayList);
        vSWatermarkIcon.icon = iImageModel;
        vSWatermarkIcon.iconWidth = 0L;
        vSWatermarkIcon.landscapeMargin = 0L;
        vSWatermarkIcon.portraitMargin = 0L;
        return vSWatermarkIcon;
    }

    public final List<String> LIZLLL() {
        IImageModel iImageModel = LJ().icon;
        if (iImageModel == null) {
            iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add("");
            iImageModel.setUrls(arrayList);
            LJ().icon = iImageModel;
        }
        return iImageModel.getUrls();
    }

    public final VSWatermarkIcon LJ() {
        VSWatermark vSWatermark = this.LJIILJJIL;
        if (vSWatermark.vsWatermarkIcon == null) {
            vSWatermark.vsWatermarkIcon = new ArrayList();
            this.LJIILJJIL.vsWatermarkIcon.add(LIZ());
            this.LJIILJJIL.vsWatermarkIcon.add(LIZ());
        }
        return this.LJIILJJIL.vsWatermarkIcon.get(0);
    }

    public final List<String> LJFF() {
        IImageModel iImageModel = LJI().icon;
        if (iImageModel == null) {
            iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
            ArrayList arrayList = new ArrayList();
            arrayList.add("");
            iImageModel.setUrls(arrayList);
            LJI().icon = iImageModel;
        }
        return iImageModel.getUrls();
    }

    public final VSWatermarkIcon LJI() {
        VSWatermark vSWatermark = this.LJIILJJIL;
        if (vSWatermark.vsWatermarkIcon == null) {
            vSWatermark.vsWatermarkIcon = new ArrayList();
            this.LJIILJJIL.vsWatermarkIcon.add(LIZ());
            this.LJIILJJIL.vsWatermarkIcon.add(LIZ());
        }
        return this.LJIILJJIL.vsWatermarkIcon.get(1);
    }

    public final String toString() {
        try {
            String str = this.LIZ;
            if (str == null) {
                str = "0";
            }
            String str2 = this.LIZJ;
            if (str2 == null) {
                str2 = "";
            }
            return O.C("TaskInfo{mVideoId='", str, "', mTitle='", str2, "'}");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vs.ca.mo.cac1", "tstr", "java/lang/Throwable", ProfileManager.VERSION);
            return super.toString();
        }
    }

    public static List<C1I3C> LIZJ() {
        Cursor cursorQuery;
        String currentUserId = C1696306dq.LIZ().getCurrentUserId();
        ArrayList arrayList = new ArrayList();
        String[] strArr = {MiPushMessage.KEY_TITLE, "download_size", "total_size", "time", "state", "error_code", "season_name", "season_id", "cover_url", "definition", "video_id", "episode_id", "video_key", "video_duration", "current_period", "item_id", "style", "position", "vertical_url", "vertical_width", "vertical_margin_l", "vertical_margin_p", "horizontal_url", "horizontal_width", "horizontal_margin_l", "horizontal_margin_p", "episode_stage_type", "download_uid"};
        String[] strArr2 = {currentUserId};
        String str = String.format("%s DESC", "time");
        if (C21693119oM.a.booleanValue()) {
            ALogger.e("VSCacheSQLHelper", new RuntimeException("query"));
        }
        try {
            cursorQuery = C21693119oM.b.getReadableDatabase().query("VSVideoCache", strArr, "download_uid=? OR download_uid IS NULL", strArr2, null, null, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vs.ca.mo.vsc1", "q", "java/lang/Throwable", ProfileManager.VERSION);
            cursorQuery = null;
        }
        if (cursorQuery == null) {
            return null;
        }
        while (cursorQuery.moveToNext()) {
            try {
                try {
                    C1I3C c1i3c = new C1I3C();
                    c1i3c.LIZJ = cursorQuery.getString(0);
                    c1i3c.LJIILIIL.LIZ = cursorQuery.getLong(1);
                    c1i3c.LJIILIIL.LIZIZ = cursorQuery.getLong(2);
                    c1i3c.LJIILIIL.LJ = cursorQuery.getLong(3);
                    c1i3c.LJIILIIL.LIZJ = cursorQuery.getInt(4);
                    c1i3c.LJIILIIL.LIZLLL = cursorQuery.getInt(5);
                    c1i3c.LIZLLL = cursorQuery.getString(6);
                    c1i3c.LJ = cursorQuery.getString(7);
                    c1i3c.LJFF = cursorQuery.getString(8);
                    c1i3c.LJII = cursorQuery.getString(9);
                    c1i3c.LIZ = cursorQuery.getString(10);
                    c1i3c.LJIIJJI = cursorQuery.getLong(11);
                    c1i3c.LJIILIIL.LJFF = cursorQuery.getString(12);
                    c1i3c.LJI = cursorQuery.getLong(13);
                    c1i3c.LIZIZ = cursorQuery.getString(14);
                    c1i3c.LJIIJ = cursorQuery.getString(15);
                    c1i3c.LJIIL = cursorQuery.getInt(16);
                    c1i3c.LJIILJJIL.position = Long.valueOf(cursorQuery.getLong(17));
                    c1i3c.LJFF().set(0, cursorQuery.getString(18));
                    c1i3c.LJI().iconWidth = Long.valueOf(cursorQuery.getLong(19));
                    c1i3c.LJI().landscapeMargin = Long.valueOf(cursorQuery.getLong(20));
                    c1i3c.LJI().portraitMargin = Long.valueOf(cursorQuery.getLong(21));
                    c1i3c.LIZLLL().set(0, cursorQuery.getString(22));
                    c1i3c.LJ().iconWidth = Long.valueOf(cursorQuery.getLong(23));
                    c1i3c.LJ().landscapeMargin = Long.valueOf(cursorQuery.getLong(24));
                    c1i3c.LJ().portraitMargin = Long.valueOf(cursorQuery.getLong(25));
                    arrayList.add(c1i3c);
                    c1i3c.LJIILL = cursorQuery.getInt(26);
                    c1i3c.LJIILLIIL = cursorQuery.getString(27);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.li.ch.vs.ca.mo.cac1", "galrec", "java/lang/Throwable", ProfileManager.VERSION);
                    cursorQuery.close();
                    return arrayList;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.vs.ca.mo.cac1", "galrec", "java/lang/Exception", ProfileManager.VERSION);
                return arrayList;
            }
        }
        cursorQuery.close();
        return arrayList;
    }

    public final void LJII() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(MiPushMessage.KEY_TITLE, this.LIZJ);
        contentValues.put("download_size", Long.valueOf(this.LJIILIIL.LIZ));
        contentValues.put("total_size", Long.valueOf(this.LJIILIIL.LIZIZ));
        contentValues.put("time", Long.valueOf(this.LJIILIIL.LJ));
        contentValues.put("state", Integer.valueOf(this.LJIILIIL.LIZJ));
        contentValues.put("error_code", Integer.valueOf(this.LJIILIIL.LIZLLL));
        contentValues.put("season_name", this.LIZLLL);
        contentValues.put("season_id", this.LJ);
        contentValues.put("cover_url", this.LJFF);
        contentValues.put("definition", this.LJII);
        contentValues.put("episode_id", Long.valueOf(this.LJIIJJI));
        contentValues.put("video_key", this.LJIILIIL.LJFF);
        contentValues.put("video_duration", Long.valueOf(this.LJI));
        contentValues.put("current_period", this.LIZIZ);
        contentValues.put("item_id", this.LJIIJ);
        contentValues.put("style", Integer.valueOf(this.LJIIL));
        contentValues.put("position", this.LJIILJJIL.position);
        contentValues.put("vertical_url", LJFF().get(0));
        contentValues.put("vertical_width", LJI().iconWidth);
        contentValues.put("vertical_margin_l", LJI().landscapeMargin);
        contentValues.put("vertical_margin_p", LJI().portraitMargin);
        contentValues.put("horizontal_url", LIZLLL().get(0));
        contentValues.put("horizontal_width", LJ().iconWidth);
        contentValues.put("horizontal_margin_l", LJ().landscapeMargin);
        contentValues.put("horizontal_margin_p", LJ().portraitMargin);
        contentValues.put("episode_stage_type", Integer.valueOf(this.LJIILL));
        contentValues.put("download_uid", this.LJIILLIIL);
        if (StringUtils.isEmpty(this.LJIILLIIL)) {
            C21693119oM.LIZJ(contentValues, "video_id=? AND download_uid IS NULL", new String[]{this.LIZ});
        } else {
            C21693119oM.LIZJ(contentValues, "video_id=? AND download_uid=?", new String[]{this.LIZ, this.LJIILLIIL});
        }
    }

    public static void LIZIZ(String str, String[] strArr) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (C21693119oM.a.booleanValue()) {
            ALogger.e("VSCacheSQLHelper", new RuntimeException("delete"));
        }
        try {
            C21693119oM.b.getWritableDatabase().delete("VSVideoCache", str, strArr);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vs.ca.mo.vsc1", "del", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
