package X;

import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.List;

@JsonAdapter(FlexModelJsonAdapter.class)
/* renamed from: X.0QAO, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QAO {

    @SerializedName("bg_list")
    public List<IVoiceLiveTheme> LIZ;

    @SerializedName("ugc_available")
    public int LIZIZ;

    @SerializedName("pre_choice")
    public String LIZJ;

    @SerializedName("animated_exts")
    public String[] LIZLLL;

    @SerializedName("image_exts")
    public String[] LJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VoiceLiveThemeListResponse{voiceLiveThemeList=");
        sb.append(this.LIZ);
        sb.append(", ugcAvailable=");
        sb.append(this.LIZIZ);
        sb.append(", lastThemeKey='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
