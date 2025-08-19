package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.interaction.mention.feed.model.MentionFeedReplyModel;
import com.ss.android.ugc.aweme.interaction.mention.feed.util.MentionFeedCommentManager;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0duw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1072910duw extends ViewModel {
    public final MutableLiveData<C1072920dux> a = new MutableLiveData<>();
    public final MutableLiveData<Integer> b;
    public List<C1072920dux> c;
    public final Map<Pair<String, String>, C1072920dux> d;
    public final Map<String, Aweme> e;
    public final MentionFeedCommentManager f;
    public final C1079880e6B g;
    public final MutableLiveData<Pair<String, String>> h;
    public final MutableLiveData<Pair<String, String>> i;
    public C1072950dv0 j;
    public final IAwemeService k;
    public final HashSet<Pair<String, String>> l;

    /* renamed from: m, reason: collision with root package name */
    public final MentionFeedReplyModel f2905m;
    public String n;
    public boolean o;

    public C1072910duw() {
        new MutableLiveData();
        this.b = new MutableLiveData<>();
        this.c = new ArrayList();
        this.d = new LinkedHashMap();
        this.e = new LinkedHashMap();
        this.f = new MentionFeedCommentManager();
        this.g = new C1079880e6B();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new C1072950dv0(0);
        this.k = AwemeService.LJIJI();
        this.l = new HashSet<>();
        new HashSet();
        this.f2905m = new MentionFeedReplyModel();
        this.n = "mention_feed_bottom_reply_bar";
    }

    public final void Yk1(C1072920dux c1072920dux, Aweme aweme, User user, String str) {
        String aid;
        String uid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (user != null) {
            uid = user.getUid();
        }
        Zk1(c1072920dux, aid, uid, true, str);
    }

    public final void Zk1(C1072920dux c1072920dux, String str, String str2, boolean z, String str3) {
        Integer numLJ;
        C1072920dux c1072920dux2;
        int i;
        Integer numLJ2;
        C1072920dux c1072920dux3;
        if (str != null && str2 != null && !C1020003s3.LIZIZ(str) && !C1020003s3.LIZIZ(str2)) {
            Pair<String, String> pair = new Pair<>(str, str2);
            this.i.postValue(pair);
            C1072920dux c1072920dux4 = (C1072920dux) ((LinkedHashMap) this.d).get(pair);
            int i2 = 0;
            if (c1072920dux4 != null) {
                c1072920dux4.LJII = false;
            }
            C1072920dux c1072920dux5 = (C1072920dux) ((LinkedHashMap) this.d).get(pair);
            if (c1072920dux5 == null || (numLJ2 = c1072920dux5.LJ()) == null || numLJ2.intValue() != 2 || ((c1072920dux3 = (C1072920dux) ((LinkedHashMap) this.d).get(pair)) != null && c1072920dux3.LJIIIIZZ())) {
                this.l.add(new Pair<>(str, str2));
                if (this.d.containsKey(pair) && (c1072920dux2 = (C1072920dux) ((LinkedHashMap) this.d).get(pair)) != null) {
                    if (z) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    c1072920dux2.LJIIIZ(i);
                }
                this.h.postValue(pair);
                if (z) {
                    if (c1072920dux != null) {
                        numLJ = c1072920dux.LJ();
                    } else {
                        numLJ = null;
                    }
                    if (c1072920dux != null) {
                        i2 = c1072920dux.LJIIIIZZ;
                    }
                    al1(str, str2, 2, i2, str3, numLJ);
                }
            }
        }
    }

    public final void al1(String aid, String fromUserId, int i, int i2, String str, Integer num) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(fromUserId, "fromUserId");
        if (!C1020003s3.LIZIZ(aid) && !C1020003s3.LIZIZ(fromUserId)) {
            if (i == 2 && !C1020003s3.LIZIZ(str)) {
                MentionFeedReplyModel.LIZ(this.f2905m, num, aid, fromUserId, str, i, i2);
            } else {
                MentionFeedReplyModel.LIZ(this.f2905m, num, aid, fromUserId, null, i, i2);
            }
        }
    }
}
