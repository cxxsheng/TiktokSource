package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Adt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2188301Adt extends C21712719rW {
    public static final C2188301Adt LIZIZ = new C2188301Adt();

    public C2188301Adt() {
        super("playlist");
    }

    public static String LJ(Throwable throwable) {
        ApiException apiException;
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        if (throwable instanceof ApiException) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(throwable.getClass().getSimpleName());
            sb.append(" with errorCode : ");
            Integer numValueOf = null;
            if ((throwable instanceof ApiException) && (apiException = (ApiException) throwable) != null) {
                numValueOf = Integer.valueOf(apiException.getErrorCode());
            }
            sb.append(numValueOf);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Local Network Failure because of ");
        sb2.append(throwable.getClass().getSimpleName());
        return StringBuilderCache.release(sb2);
    }

    public final void LJIIJ(int i, boolean z, boolean z2, String str, int i2) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddSongViewModel");
        sb.append(" - SearchInPlaylist");
        String strRelease = StringBuilderCache.release(sb);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("totalSongCount", i);
        jSONObject.put("songCountThisRequest", i2);
        jSONObject.put("hasMore", z);
        jSONObject.put("success", z2);
        if (str != null) {
            jSONObject.put("errorMessage", str);
        }
        d(strRelease, jSONObject);
    }

    public final void LJFF(String scene, int i, boolean z, boolean z2, String str, int i2) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene);
        sb.append(" - GetMixedSongList");
        String strRelease = StringBuilderCache.release(sb);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("totalSongListCount", i);
        jSONObject.put("songListCountThisRequest", i2);
        jSONObject.put("hasMore", z);
        jSONObject.put("success", z2);
        if (str != null) {
            jSONObject.put("errorMessage", str);
        }
        d(strRelease, jSONObject);
    }

    public final void LJIIIZ(boolean z, String str, boolean z2, boolean z3, int i, int i2) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AddSongViewModel");
        sb.append(" - PlaylistAddPageDataLoad");
        String strRelease = StringBuilderCache.release(sb);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("totalSongCount", i);
        jSONObject.put("songCountThisRequest", i2);
        jSONObject.put("hasMore", z);
        jSONObject.put("success", z2);
        jSONObject.put("isCollection", z3);
        if (str != null) {
            jSONObject.put("errorMessage", str);
        }
        d(strRelease, jSONObject);
    }

    public final void LJII(int i, int i2, String scene, String playlistId, boolean z, boolean z2, String str) throws JSONException {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene);
        sb.append(" - GetPlaylistDetail");
        String strRelease = StringBuilderCache.release(sb);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("playlistId", playlistId);
        jSONObject.put("totalSongCount", i);
        jSONObject.put("songCountThisRequest", i2);
        jSONObject.put("hasMore", z);
        jSONObject.put("success", z2);
        if (str != null) {
            jSONObject.put("errorMessage", str);
        }
        d(strRelease, jSONObject);
    }
}
