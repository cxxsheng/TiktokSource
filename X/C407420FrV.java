package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.follow.AddButtonType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.social.relation.Story24BlurStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0FrV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C407420FrV implements Cloneable {

    @SerializedName("user_id")
    public final String a;

    @SerializedName("sec_user_id")
    public final String b;

    @SerializedName("recommend_item_list")
    public final List<Aweme> c;

    @SerializedName("story24_blur_cover_list")
    public final List<Story24BlurStruct> d;

    @SerializedName("add_button_type")
    public final Integer e;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendFollowStruct(uid=");
        sb.append(this.a);
        sb.append(", secUid=");
        sb.append(this.b);
        sb.append(", awemeList=");
        sb.append(this.c);
        sb.append(", storyCoverList=");
        sb.append(this.d);
        sb.append(", addButtonType=");
        sb.append(this.e);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZIZ() {
        return this.e;
    }

    public final List<Aweme> LIZJ() {
        return this.c;
    }

    public final String LJFF() {
        return this.a;
    }

    public final int hashCode() {
        String str = this.a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C407420FrV clone() {
        String str = this.a;
        String str2 = this.b;
        List<Aweme> list = this.c;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<Aweme> it = list.iterator();
            while (it.hasNext()) {
                Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(it.next().m838clone());
                if (awemeLLIIIZ != null) {
                    arrayList.add(awemeLLIIIZ);
                }
            }
        }
        return new C407420FrV(str, str2, arrayList, this.d, Integer.valueOf(AddButtonType.ADD_BUTTON_UNKNOWN.getType()));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C407420FrV)) {
            return false;
        }
        return TextUtils.equals(((C407420FrV) obj).a, this.a);
    }

    public C407420FrV(String str, String str2, List<Aweme> list, List<Story24BlurStruct> list2, Integer num) {
        this.a = str;
        this.b = str2;
        this.c = list;
        this.d = list2;
        this.e = num;
    }
}
