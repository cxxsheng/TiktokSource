package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.CompatConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ExtConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.ImagesPreviewConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.InputAreaConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.RichEditorConfig;
import com.ss.android.ugc.aweme.comment.api.bravo.config.WordCountConfig;
import com.ss.android.ugc.aweme.comment.param.CommentPublishScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.experiment.CommentMultiImageCountSetting;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;

/* renamed from: X.0dMx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1051840dMx {
    public static final BravoInputConfig LJIIJ = new BravoInputConfig(CommentPublishScene.UNKNOWN, null, new InputAreaConfig(true, "问问用过的人", 100, null), new RichEditorConfig(false, false, false, true, false, false, false, false, true, true, null, new ArrayList(), false), null, new ExtConfig(true, false, false, true, false, null), new WordCountConfig(true, 0, false), new ImagesPreviewConfig(CommentMultiImageCountSetting.LIZ()), null, null, null, null, false, null, new CompatConfig("embed", false, null, null, 32));
    public final Fragment LIZ;
    public final RecyclerView LIZIZ;
    public final Aweme LIZJ;
    public final String LIZLLL;
    public final InterfaceC1050040dK3 LJ;
    public final InterfaceC1050100dK9 LJFF;
    public BravoInputConfig LJI = LJIIJ;
    public final MutableLiveData<VideoCommentPageParam> LJII;
    public C1050140dKD LJIIIIZZ;
    public boolean LJIIIZ;

    public C1051840dMx(Fragment fragment, RecyclerView recyclerView, Aweme aweme, String str, InterfaceC1050040dK3 interfaceC1050040dK3, VideoCommentPageParam videoCommentPageParam, InterfaceC1050100dK9 interfaceC1050100dK9) {
        this.LIZ = fragment;
        this.LIZIZ = recyclerView;
        this.LIZJ = aweme;
        this.LIZLLL = str;
        this.LJ = interfaceC1050040dK3;
        this.LJFF = interfaceC1050100dK9;
        this.LJII = new MutableLiveData<>(videoCommentPageParam);
    }
}
