package Y;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.aggregation.vm.StoryFeedViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes21.dex */
public class ACallableS1S1101000_27 implements Callable {
    public final int $t;
    public int i2;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS1S1101000_27 aCallableS1S1101000_27) {
        StoryFeedRepository storyFeedRepository;
        List<Aweme> listLIZLLL;
        StoryFeedViewModel storyFeedViewModel = (StoryFeedViewModel) aCallableS1S1101000_27.l1;
        if (!storyFeedViewModel.u) {
            Iterator<Map.Entry<String, Aweme>> it = storyFeedViewModel.f8541m.entrySet().iterator();
            while (it.hasNext()) {
                Aweme value = it.next().getValue();
                if (TextUtils.equals(value.getAuthorUid(), aCallableS1S1101000_27.s0) && (storyFeedRepository = ((StoryFeedViewModel) aCallableS1S1101000_27.l1).j.get(value.getAid())) != null && (listLIZLLL = storyFeedRepository.LIZLLL()) != null) {
                    int i = aCallableS1S1101000_27.i2;
                    for (Aweme aweme : listLIZLLL) {
                        if (aweme != null) {
                            aweme.setNeedMarkFriend(false);
                            RelationDynamicLabel relationLabel = aweme.getRelationLabel();
                            if (relationLabel != null) {
                                relationLabel.setMarkFriendLabelStatus(i);
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Not initialized variable reg: 10, insn: 0x0101: IF  (r10 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:85:? (LINE:17236225), block:B:60:0x0101 */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ff A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS1S1101000_27 r12) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS1S1101000_27.call$0(Y.ACallableS1S1101000_27):java.lang.Object");
    }

    public ACallableS1S1101000_27(Object obj, String str, int i, int i2) {
        this.$t = i2;
        this.l1 = obj;
        this.s0 = str;
        this.i2 = i;
    }
}
