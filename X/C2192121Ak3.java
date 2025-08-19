package X;

import android.app.Activity;
import android.graphics.Bitmap;
import androidx.lifecycle.MutableLiveData;
import bytedance.io.BdFileSystem;
import bytedance.io.BdMediaFileSystem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

/* renamed from: X.1Ak3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2192121Ak3 extends C1363370lTQ {
    public SongListInfo c;
    public final MutableLiveData<String> d = new MutableLiveData<>();
    public final MutableLiveData<String> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();
    public final MutableLiveData<String> i = new MutableLiveData<>();
    public Bitmap j;
    public String k;

    public final void Yk1(Activity activity, Bitmap bitmap) {
        String id;
        boolean zCompress;
        OutputStream outputStream;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(new SimpleDateFormat("yyyyMMdd_HHmmssSS", Locale.CHINA).format(new Date()));
        sb.append("_musiclistCover_");
        SongListInfo songListInfo = this.c;
        if (songListInfo != null) {
            id = songListInfo.getId();
        } else {
            id = null;
        }
        sb.append(id);
        sb.append(".png");
        try {
            outputStream = BdFileSystem.getOutputStream(activity, BdMediaFileSystem.createImageUri(activity, StringBuilderCache.release(sb)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.pla6.de.mus69", "dosabitint1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        if (outputStream != null) {
            zCompress = bitmap.compress(Bitmap.CompressFormat.PNG, 100, outputStream);
        } else {
            zCompress = false;
        }
        this.h.postValue(Boolean.valueOf(zCompress));
    }
}
