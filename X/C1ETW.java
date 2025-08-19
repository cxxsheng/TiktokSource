package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ETW, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1ETW extends AbstractC2286021ETd {
    public final String e;
    public final List<C1ETO> f;
    public final int g;
    public boolean h;

    @Override // X.AbstractC2286021ETd, X.AbstractC2285991ETa
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C1ETW clone() {
        return new C1ETW(this.e, this.f, this.g, this.d);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SysRecommendKeyWordsMsg(info='");
        sb.append(this.e);
        sb.append("', keywords=");
        sb.append(this.f);
        sb.append(", category=");
        sb.append(this.g);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1ETW(String info, List<C1ETO> keywords, int i, int i2) {
        super(i2);
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(keywords, "keywords");
        this.e = info;
        this.f = keywords;
        this.g = i;
    }
}
