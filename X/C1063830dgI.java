package X;

import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dgI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063830dgI {
    public final CommentMentionEditText LIZ;
    public boolean LIZIZ;
    public final List<C1063860dgL> LIZJ;
    public final List<C781730Uem<?>> LIZLLL;
    public final List<AbstractC1063810dgG<?>> LJ;

    public C1063830dgI(C1055690dTA inputContext, CommentMentionEditText commentMentionEditText) {
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        this.LIZ = commentMentionEditText;
        this.LIZJ = new ArrayList();
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
        this.LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(new C781730Uem(1000, 0, MentionEditText.MentionSpan.class), new C781730Uem(LivePhotoEditExperiments.DEFAULT, 18, C1042130d7I.class));
    }
}
