package Y;

import X.C1621630sBy;
import X.C787460Uo1;
import X.C866380Xs1;
import android.content.res.Resources;
import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.android.livesdk.interactivity.publicscreen.widget.TextMessageWidget;
import com.google.gson.JsonElement;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.FeedAvatarView;
import com.ss.android.ugc.aweme.live.feedpage.UserLiveStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.functions.Consumer;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class AConsumerS276S0200000_19 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Resources.NotFoundException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS276S0200000_19 aConsumerS276S0200000_19, Object obj) {
        TextMessageWidget textMessageWidget = (TextMessageWidget) aConsumerS276S0200000_19.l0;
        TextView textView = (TextView) aConsumerS276S0200000_19.l1;
        Long l = (Long) obj;
        textMessageWidget.getClass();
        if (l.longValue() <= 0) {
            textMessageWidget.k.setVisibility(8);
        } else {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a7f1, l));
        }
    }

    public static final void accept$1(AConsumerS276S0200000_19 aConsumerS276S0200000_19, Object obj) {
        UserLiveStatus userLiveStatus = (UserLiveStatus) aConsumerS276S0200000_19.l0;
        User user = (User) aConsumerS276S0200000_19.l1;
        JsonElement jsonElement = (JsonElement) ((Map) obj).get(Long.valueOf(userLiveStatus.LIZJ()));
        if (jsonElement != null) {
            user.roomData = jsonElement.toString();
        }
    }

    public static final void accept$2(AConsumerS276S0200000_19 aConsumerS276S0200000_19, Object obj) {
        C787460Uo1 c787460Uo1 = (C787460Uo1) obj;
        Aweme aweme = ((FeedAvatarView) aConsumerS276S0200000_19.l1).d;
        if (aweme != null && aweme.getAuthor() != null && TextUtils.equals(((FeedAvatarView) aConsumerS276S0200000_19.l1).d.getAuthorUid(), String.valueOf(c787460Uo1.LIZ)) && TextUtils.equals(((User) aConsumerS276S0200000_19.l0).getUid(), String.valueOf(c787460Uo1.LIZ))) {
            ((User) aConsumerS276S0200000_19.l0).roomId = c787460Uo1.LIZIZ;
            if (!CommonAdDataBaseUtils.LJJLL(((FeedAvatarView) aConsumerS276S0200000_19.l1).d) && !((User) aConsumerS276S0200000_19.l0).isLive() && ((User) aConsumerS276S0200000_19.l0).liveStatus != 0) {
                FeedAvatarView feedAvatarView = (FeedAvatarView) aConsumerS276S0200000_19.l1;
                feedAvatarView.LJIJI(feedAvatarView.d.getAuthor());
            }
        }
    }

    public static final void accept$3(AConsumerS276S0200000_19 aConsumerS276S0200000_19, Object obj) throws Resources.NotFoundException {
        String uid;
        String string;
        C787460Uo1 c787460Uo1 = (C787460Uo1) obj;
        User author = ((Aweme) aConsumerS276S0200000_19.l0).getAuthor();
        Long lValueOf = null;
        if (author != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        if (c787460Uo1 != null) {
            string = Long.valueOf(c787460Uo1.LIZ).toString();
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(uid, string)) {
            User author2 = ((Aweme) aConsumerS276S0200000_19.l0).getAuthor();
            if (author2 != null) {
                if (c787460Uo1 != null) {
                    lValueOf = Long.valueOf(c787460Uo1.LIZIZ);
                }
                Intrinsics.checkNotNull(lValueOf);
                author2.roomId = lValueOf.longValue();
            }
            User author3 = ((Aweme) aConsumerS276S0200000_19.l0).getAuthor();
            if (author3 != null && !author3.isLive()) {
                ((C866380Xs1) aConsumerS276S0200000_19.l1).LIZJ((Aweme) aConsumerS276S0200000_19.l0);
            }
        }
    }

    public AConsumerS276S0200000_19(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
