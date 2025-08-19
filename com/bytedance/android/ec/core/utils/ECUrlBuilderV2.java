package com.bytedance.android.ec.core.utils;

import X.C02GJ;
import X.C19884512kK;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

@Deprecated(message = "狗屎，不要用")
/* loaded from: classes53.dex */
public final class ECUrlBuilderV2 {
    public final boolean forceReplace;
    public final List<C19884512kK> mList;
    public String mUrl;

    public final boolean getForceReplace() {
        return this.forceReplace;
    }

    public final String getMUrl() {
        return this.mUrl;
    }

    public String toString() {
        return build();
    }

    public final String build() {
        if (this.mList.isEmpty()) {
            return this.mUrl;
        }
        Iterator<C19884512kK> it = this.mList.iterator();
        while (it.hasNext()) {
            C19884512kK next = it.next();
            String str = this.mUrl;
            String str2 = next.a;
            Intrinsics.checkNotNullExpressionValue(str2, "getName(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null) && !this.forceReplace) {
                it.remove();
            }
        }
        String strLIZIZ = C02GJ.LIZIZ(this.mList, "UTF-8");
        if (this.mUrl.length() == 0) {
            Intrinsics.checkNotNull(strLIZIZ);
            return strLIZIZ;
        }
        if (StringsKt__StringsKt.indexOf$default((CharSequence) this.mUrl, '?', 0, false, 6, (Object) null) >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mUrl);
            sb.append('&');
            sb.append(strLIZIZ);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.mUrl);
        sb2.append('?');
        sb2.append(strLIZIZ);
        return StringBuilderCache.release(sb2);
    }

    public final void setMUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mUrl = str;
    }

    public final ECUrlBuilderV2 addParam(String str, int i) {
        this.mList.add(new C19884512kK(str, String.valueOf(i)));
        return this;
    }

    public ECUrlBuilderV2(String mUrl, boolean z) {
        Intrinsics.checkNotNullParameter(mUrl, "mUrl");
        this.mUrl = mUrl;
        this.forceReplace = z;
        this.mList = new ArrayList();
    }

    public final ECUrlBuilderV2 addParam(String str, long j) {
        this.mList.add(new C19884512kK(str, String.valueOf(j)));
        return this;
    }

    public final ECUrlBuilderV2 addParam(String str, double d) {
        this.mList.add(new C19884512kK(str, String.valueOf(d)));
        return this;
    }

    public final ECUrlBuilderV2 addParam(String str, String str2) {
        this.mList.add(new C19884512kK(str, str2));
        return this;
    }
}
