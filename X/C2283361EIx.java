package X;

import android.graphics.Typeface;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1EIx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2283361EIx {
    public static C2283371EIy LIZIZ(String str) {
        C2283371EIy c2283371EIy = new C2283371EIy();
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{" "}, false, 0, 6, (Object) null);
        int size = listSplit$default.size();
        for (int i = 0; i < size; i++) {
            if (StringsKt__StringsKt.contains$default((CharSequence) listSplit$default.get(i), (CharSequence) "px", false, 2, (Object) null)) {
                c2283371EIy.LIZLLL = Float.valueOf(Float.parseFloat(StringsKt__StringsJVMKt.replace$default((String) listSplit$default.get(i), "px", "", false, 4, (Object) null)));
            } else if (!Intrinsics.areEqual(listSplit$default.get(i), "small-caps")) {
                if (!Intrinsics.areEqual(listSplit$default.get(i), "italic") && !Intrinsics.areEqual(listSplit$default.get(i), LiveAudienceAvatarConfig.DEFAULT)) {
                    if (c2283371EIy.LIZJ != null) {
                        c2283371EIy.LIZJ = C2283351EIw.LIZ.get(listSplit$default.get(i));
                    } else if (Intrinsics.areEqual(listSplit$default.get(i), "serif") || Intrinsics.areEqual(listSplit$default.get(i), "sans-serif") || Intrinsics.areEqual(listSplit$default.get(i), "cursive") || Intrinsics.areEqual(listSplit$default.get(i), "monospace") || Intrinsics.areEqual(listSplit$default.get(i), "fantasy")) {
                        c2283371EIy.LIZIZ = (String) listSplit$default.get(i);
                    }
                } else {
                    c2283371EIy.LIZ = (String) listSplit$default.get(i);
                }
            }
        }
        return c2283371EIy;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public static Typeface LIZ(int i, String str, String str2) {
        int i2;
        boolean zAreEqual = Intrinsics.areEqual(str2, "italic");
        if (i > 500) {
            if (zAreEqual) {
                i2 = 3;
            } else {
                i2 = 1;
            }
        } else if (zAreEqual) {
            i2 = 2;
        } else {
            i2 = 0;
        }
        switch (str.hashCode()) {
            case -1536685117:
                if (str.equals("sans-serif")) {
                    Typeface typefaceCreate = Typeface.create(Typeface.SANS_SERIF, i2);
                    Intrinsics.checkExpressionValueIsNotNull(typefaceCreate, "Typeface.create(Typeface…ANS_SERIF, typefaceStyle)");
                    return typefaceCreate;
                }
                break;
            case -1431958525:
                if (str.equals("monospace")) {
                    Typeface typefaceCreate2 = Typeface.create(Typeface.MONOSPACE, i2);
                    Intrinsics.checkExpressionValueIsNotNull(typefaceCreate2, "Typeface.create(Typeface.MONOSPACE, typefaceStyle)");
                    return typefaceCreate2;
                }
                break;
            case -1081737434:
                if (str.equals("fantasy")) {
                    Typeface typefaceCreate3 = Typeface.create(Typeface.SANS_SERIF, i2);
                    Intrinsics.checkExpressionValueIsNotNull(typefaceCreate3, "Typeface.create(Typeface…ANS_SERIF, typefaceStyle)");
                    return typefaceCreate3;
                }
                break;
            case 109326717:
                if (str.equals("serif")) {
                    Typeface typefaceCreate4 = Typeface.create(Typeface.SERIF, i2);
                    Intrinsics.checkExpressionValueIsNotNull(typefaceCreate4, "Typeface.create(Typeface.SERIF, typefaceStyle)");
                    return typefaceCreate4;
                }
                break;
            case 1126973893:
                if (str.equals("cursive")) {
                    Typeface typefaceCreate5 = Typeface.create(Typeface.SANS_SERIF, i2);
                    Intrinsics.checkExpressionValueIsNotNull(typefaceCreate5, "Typeface.create(Typeface…ANS_SERIF, typefaceStyle)");
                    return typefaceCreate5;
                }
                break;
        }
        Typeface typefaceCreate6 = Typeface.create(Typeface.SERIF, i2);
        Intrinsics.checkExpressionValueIsNotNull(typefaceCreate6, "Typeface.create(Typeface.SERIF, typefaceStyle)");
        return typefaceCreate6;
    }
}
