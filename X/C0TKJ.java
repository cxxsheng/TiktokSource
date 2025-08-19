package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.publish.EditorPerfOptSwitch;
import com.ss.android.ugc.aweme.shortvideo.model.AnchorNoteModel;
import com.ss.android.ugc.aweme.shortvideo.util.AnchorStage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt___StringsKt;

/* renamed from: X.0TKJ, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TKJ {
    /* JADX WARN: Removed duplicated region for block: B:221:0x029e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.LinkedHashMap LIZ(X.C0TKK r20, com.ss.android.ugc.aweme.shortvideo.util.AnchorStage r21) {
        /*
            Method dump skipped, instructions count: 674
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0TKJ.LIZ(X.0TKK, com.ss.android.ugc.aweme.shortvideo.util.AnchorStage):java.util.LinkedHashMap");
    }

    public static void LIZIZ(AnchorStage type, String msg, C0TKK c0tkk) {
        String strRelease;
        boolean z;
        String strDropLast;
        String strDropLast2;
        String strDropLast3;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (EditorPerfOptSwitch.LIZ().getPublishTaskForbidAnchorNoteOpt()) {
            return;
        }
        switch (C748610TIa.LIZ[type.ordinal()]) {
            case 1:
            case 2:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("album_");
                sb.append(msg);
                strRelease = StringBuilderCache.release(sb);
                break;
            case 3:
            case 4:
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("record_");
                sb2.append(msg);
                strRelease = StringBuilderCache.release(sb2);
                break;
            case 5:
            case 6:
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("edit_");
                sb3.append(msg);
                strRelease = StringBuilderCache.release(sb3);
                break;
            case 7:
            case 8:
            case 9:
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("publish_");
                sb4.append(msg);
                strRelease = StringBuilderCache.release(sb4);
                break;
            case 10:
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("aweme_");
                sb5.append(msg);
                strRelease = StringBuilderCache.release(sb5);
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        LinkedHashMap linkedHashMapLIZ = LIZ(c0tkk, type);
        AnchorNoteModel anchorNoteModel = c0tkk.LJI;
        ArrayList<ArrayList<String>> anchorFieldMap = null;
        if (anchorNoteModel != null) {
            ArrayList<ArrayList<String>> anchorFieldMap2 = anchorNoteModel.getAnchorFieldMap();
            if (anchorFieldMap2 != null && !anchorFieldMap2.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                String string = LIZ(null, null).toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (!Intrinsics.areEqual(linkedHashMapLIZ.toString(), string)) {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(anchorNoteModel.getAnchorChangeCode());
                    sb6.append(type.ordinal());
                    sb6.append('_');
                    anchorNoteModel.setAnchorChangeCode(StringBuilderCache.release(sb6));
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(anchorNoteModel.getAnchorCodeMeaning());
                    String strName = type.name();
                    Locale ROOT = Locale.ROOT;
                    Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                    String lowerCase = strName.toLowerCase(ROOT);
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    sb7.append(lowerCase);
                    sb7.append("__");
                    anchorNoteModel.setAnchorCodeMeaning(StringBuilderCache.release(sb7));
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(anchorNoteModel.getAnchorChangeMsg());
                    sb8.append(strRelease);
                    sb8.append("__");
                    anchorNoteModel.setAnchorChangeMsg(StringBuilderCache.release(sb8));
                }
            } else {
                ArrayList<ArrayList<String>> anchorFieldMap3 = anchorNoteModel.getAnchorFieldMap();
                Intrinsics.checkNotNull(anchorFieldMap3);
                if (((ArrayList) CollectionsKt___CollectionsKt.last((List) anchorFieldMap3)).size() > 2) {
                    String string2 = linkedHashMapLIZ.toString();
                    ArrayList<ArrayList<String>> anchorFieldMap4 = anchorNoteModel.getAnchorFieldMap();
                    Intrinsics.checkNotNull(anchorFieldMap4);
                    if (!Intrinsics.areEqual(string2, ((ArrayList) CollectionsKt___CollectionsKt.last((List) anchorFieldMap4)).get(2))) {
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append(anchorNoteModel.getAnchorChangeCode());
                        sb9.append(type.ordinal());
                        sb9.append('_');
                        anchorNoteModel.setAnchorChangeCode(StringBuilderCache.release(sb9));
                        StringBuilder sb10 = StringBuilderCache.get();
                        sb10.append(anchorNoteModel.getAnchorCodeMeaning());
                        String strName2 = type.name();
                        Locale ROOT2 = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT2, "ROOT");
                        String lowerCase2 = strName2.toLowerCase(ROOT2);
                        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                        sb10.append(lowerCase2);
                        sb10.append("__");
                        anchorNoteModel.setAnchorCodeMeaning(StringBuilderCache.release(sb10));
                        StringBuilder sb11 = StringBuilderCache.get();
                        sb11.append(anchorNoteModel.getAnchorChangeMsg());
                        sb11.append(strRelease);
                        sb11.append("__");
                        anchorNoteModel.setAnchorChangeMsg(StringBuilderCache.release(sb11));
                    }
                }
            }
            ArrayList<ArrayList<String>> anchorFieldMap5 = anchorNoteModel.getAnchorFieldMap();
            if (anchorFieldMap5 != null) {
                String strName3 = type.name();
                Locale ROOT3 = Locale.ROOT;
                Intrinsics.checkNotNullExpressionValue(ROOT3, "ROOT");
                String lowerCase3 = strName3.toLowerCase(ROOT3);
                Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                anchorFieldMap5.add(CollectionsKt__CollectionsKt.arrayListOf(String.valueOf(type.ordinal()), lowerCase3, linkedHashMapLIZ.toString()));
            }
            if (type == AnchorStage.CREATE_AWEME) {
                String anchorChangeCode = anchorNoteModel.getAnchorChangeCode();
                if (anchorChangeCode != null && anchorChangeCode.length() != 0) {
                    String anchorChangeCode2 = anchorNoteModel.getAnchorChangeCode();
                    if (anchorChangeCode2 != null) {
                        strDropLast3 = StringsKt___StringsKt.dropLast(anchorChangeCode2, 1);
                    } else {
                        strDropLast3 = null;
                    }
                    anchorNoteModel.setAnchorChangeCode(strDropLast3);
                }
                String anchorChangeMsg = anchorNoteModel.getAnchorChangeMsg();
                if (anchorChangeMsg != null && anchorChangeMsg.length() != 0) {
                    String anchorChangeMsg2 = anchorNoteModel.getAnchorChangeMsg();
                    if (anchorChangeMsg2 != null) {
                        strDropLast2 = StringsKt___StringsKt.dropLast(anchorChangeMsg2, 2);
                    } else {
                        strDropLast2 = null;
                    }
                    anchorNoteModel.setAnchorChangeMsg(strDropLast2);
                }
                String anchorCodeMeaning = anchorNoteModel.getAnchorCodeMeaning();
                if (anchorCodeMeaning != null && anchorCodeMeaning.length() != 0) {
                    String anchorCodeMeaning2 = anchorNoteModel.getAnchorCodeMeaning();
                    if (anchorCodeMeaning2 != null) {
                        strDropLast = StringsKt___StringsKt.dropLast(anchorCodeMeaning2, 2);
                    } else {
                        strDropLast = null;
                    }
                    anchorNoteModel.setAnchorCodeMeaning(strDropLast);
                }
            }
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb12 = StringBuilderCache.get();
        sb12.append("stage = ");
        String strName4 = type.name();
        Locale ROOT4 = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT4, "ROOT");
        String lowerCase4 = strName4.toLowerCase(ROOT4);
        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
        sb12.append(lowerCase4);
        sb12.append("  msg = ");
        sb12.append(strRelease);
        sb12.append("  filedMap = ");
        AnchorNoteModel anchorNoteModel2 = c0tkk.LJI;
        if (anchorNoteModel2 != null) {
            anchorFieldMap = anchorNoteModel2.getAnchorFieldMap();
        }
        sb12.append(anchorFieldMap);
        C1G59.LJIILJJIL(c0ghi, "anchor", StringBuilderCache.release(sb12));
    }
}
