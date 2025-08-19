package com.bytedance.android.ec.core.utils;

import X.C02GJ;
import X.C19884512kK;
import X.C346290Db6;
import android.text.TextUtils;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class ECUrlBuilder {
    public static final C346290Db6 Companion = new Object() { // from class: X.0Db6
    };
    public final List<C19884512kK> mList;
    public String mUrl;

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
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) str2, false, 2, (Object) null)) {
                C346290Db6 c346290Db6 = Companion;
                String strReplace = this.mUrl;
                String str3 = next.a;
                Intrinsics.checkNotNullExpressionValue(str3, "getName(...)");
                String str4 = next.b;
                c346290Db6.getClass();
                if (!TextUtils.isEmpty(strReplace) && !TextUtils.isEmpty(str3)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append('(');
                    sb.append(str3);
                    sb.append("=[^&]*)");
                    Regex regex = new Regex(StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str3);
                    sb2.append('=');
                    sb2.append(str4);
                    strReplace = regex.replace(strReplace, StringBuilderCache.release(sb2));
                }
                this.mUrl = strReplace;
                it.remove();
            }
        }
        String strLIZIZ = C02GJ.LIZIZ(this.mList, "UTF-8");
        if (this.mUrl.length() == 0) {
            Intrinsics.checkNotNull(strLIZIZ);
            return strLIZIZ;
        }
        if (StringsKt__StringsKt.indexOf$default((CharSequence) this.mUrl, '?', 0, false, 6, (Object) null) >= 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(this.mUrl);
            sb3.append('&');
            sb3.append(strLIZIZ);
            return StringBuilderCache.release(sb3);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(this.mUrl);
        sb4.append('?');
        sb4.append(strLIZIZ);
        return StringBuilderCache.release(sb4);
    }

    public final void setMUrl(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mUrl = str;
    }

    public ECUrlBuilder(String mUrl) {
        Intrinsics.checkNotNullParameter(mUrl, "mUrl");
        this.mUrl = mUrl;
        this.mList = new ArrayList();
    }

    public final ECUrlBuilder addParam(String str, int i) {
        this.mList.add(new C19884512kK(str, String.valueOf(i)));
        return this;
    }

    public final ECUrlBuilder addNotNullParam(String str, String str2) {
        if (StringUtilKt.isNotNullOrEmpty(str2)) {
            this.mList.add(new C19884512kK(str, str2));
        }
        return this;
    }

    public final ECUrlBuilder addParam(String str, long j) {
        this.mList.add(new C19884512kK(str, String.valueOf(j)));
        return this;
    }

    public final ECUrlBuilder addParam(String str, double d) {
        this.mList.add(new C19884512kK(str, String.valueOf(d)));
        return this;
    }

    public final ECUrlBuilder addParam(String str, String str2) {
        this.mList.add(new C19884512kK(str, str2));
        return this;
    }
}
