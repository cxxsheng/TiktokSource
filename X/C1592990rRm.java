package X;

import android.text.SpannableString;
import android.text.style.CharacterStyle;
import android.text.style.ReplacementSpan;
import com.GlobalProxyLancet;
import com.bytedance.live.richcontent.ResourceInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1592990rRm implements InterfaceC1596820rXx {
    public final C1589190rLe LIZ;
    public final C1594230rTm LIZIZ;
    public SpannableString LIZJ;
    public Map<InterfaceC1589480rM7, C961290b0u> LIZLLL;
    public List<ResourceInfo> LJ;

    public final C1592980rRl LIZJ() {
        SpannableString spannableString = this.LIZJ;
        if (spannableString == null) {
            spannableString = new SpannableString("");
        }
        return new C1592980rRl(spannableString, LJ(), this.LIZ, this.LIZLLL, this.LJ);
    }

    public final boolean LJ() {
        List<ResourceInfo> list = this.LJ;
        if (list == null) {
            return true;
        }
        for (Object obj : list) {
            if (((ResourceInfo) obj).LIZJ == ResourceInfo.State.READY) {
                if (obj == null) {
                    return true;
                }
                return false;
            }
        }
        return true;
    }

    public final List<ResourceInfo> LIZLLL() {
        List<ResourceInfo> list = this.LJ;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((ResourceInfo) obj).LIZJ == ResourceInfo.State.READY) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    public C1592990rRm(C1589190rLe richContent, C1594220rTl config) {
        Intrinsics.checkNotNullParameter(richContent, "richContent");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = richContent;
        this.LIZIZ = config;
    }

    public C1592990rRm(C1592980rRl rendResult, C1594220rTl config) {
        Map<InterfaceC1589480rM7, C961290b0u> mutableMap;
        SpannableString spannableString;
        Intrinsics.checkNotNullParameter(rendResult, "rendResult");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = rendResult.LIZJ;
        this.LIZIZ = config;
        Map<InterfaceC1589480rM7, C961290b0u> map = rendResult.LIZLLL;
        if (map != null) {
            mutableMap = MapsKt__MapsKt.toMutableMap(map);
        } else {
            mutableMap = null;
        }
        this.LIZLLL = mutableMap;
        List<ResourceInfo> list = rendResult.LJ;
        this.LJ = list != null ? CollectionsKt___CollectionsKt.toMutableList((Collection) list) : null;
        if (config.LIZIZ) {
            spannableString = new SpannableString(rendResult.LIZ);
        } else {
            spannableString = rendResult.LIZ;
        }
        this.LIZJ = spannableString;
    }

    @Override // X.InterfaceC1596820rXx
    public final void LIZ(InterfaceC1589480rM7 content, ReplacementSpan replacementSpan) {
        Map<InterfaceC1589480rM7, C961290b0u> map;
        C961290b0u c961290b0u;
        Intrinsics.checkNotNullParameter(content, "content");
        SpannableString spannableString = this.LIZJ;
        if (spannableString != null && (map = this.LIZLLL) != null && (c961290b0u = map.get(content)) != null) {
            int i = c961290b0u.LIZ;
            int i2 = c961290b0u.LIZIZ;
            ReplacementSpan[] existSpans = (ReplacementSpan[]) spannableString.getSpans(i, i2, ReplacementSpan.class);
            Intrinsics.checkNotNullExpressionValue(existSpans, "existSpans");
            if (existSpans.length != 0) {
                for (ReplacementSpan replacementSpan2 : existSpans) {
                    spannableString.removeSpan(replacementSpan2);
                }
            }
            if (replacementSpan != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, replacementSpan, i, i2, 33);
            }
        }
    }

    @Override // X.InterfaceC1596820rXx
    public final void LIZIZ(InterfaceC1589480rM7 content, CharacterStyle span) {
        Map<InterfaceC1589480rM7, C961290b0u> map;
        C961290b0u c961290b0u;
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(span, "span");
        SpannableString spannableString = this.LIZJ;
        if (spannableString != null && (map = this.LIZLLL) != null && (c961290b0u = map.get(content)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, span, c961290b0u.LIZ, c961290b0u.LIZIZ, 33);
        }
    }
}
