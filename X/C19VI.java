package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.VisualSpeechParagraph;
import com.ss.android.ugc.aweme.feed.model.search.VideoAbstract;
import com.ss.android.ugc.aweme.feed.model.search.VideoFullText;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import java.util.List;
import java.util.Set;

/* renamed from: X.19VI, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19VI extends VideoItemParams {
    public static final /* synthetic */ int q = 0;
    public final VideoItemParams b;
    public int c;
    public long d;
    public List<VisualSpeechParagraph> h;
    public List<? extends TextExtraStruct> i;
    public Set<Integer> j;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public VideoFullText f4514m;
    public VideoAbstract n;
    public Integer o;
    public String p;
    public Fragment a = null;
    public final String e = "ai_to_text";
    public String f = "";
    public String g = "";
    public final C533930Kq4 k = new C533930Kq4();

    public C19VI(VideoItemParams videoItemParams) {
        this.b = videoItemParams;
    }
}
