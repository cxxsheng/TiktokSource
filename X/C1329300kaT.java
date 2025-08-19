package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.setting.performance.CreationEditQuickPublishText;
import com.ss.android.ugc.aweme.setting.performance.MomentStoryDisplayName;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS22S2000000_12;
import kotlin.jvm.internal.ALambdaS27S0001000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0kaT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329300kaT {
    public static boolean LIZ;
    public static boolean LIZIZ;

    public static String LIZ(int i, String str) {
        String strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "\n", "<br/>", false, 4, (Object) null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<p style = \" font-size:");
        sb.append(i);
        sb.append("px;font-weight:bold;\">");
        sb.append(strReplace$default);
        sb.append("</p>");
        return StringBuilderCache.release(sb);
    }

    public static void LIZIZ(final FragmentActivity fragmentActivity, String str, List list, final int i) {
        int i2;
        final String strLIZ;
        int end;
        if (fragmentActivity != null && str != null && str.length() != 0) {
            final String string = null;
            if (0 == 0) {
                if (str.length() >= 100) {
                    i2 = 16;
                } else {
                    i2 = 24;
                }
                if (list != null && !list.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    int i3 = 0;
                    for (Object obj : list) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        TextExtraStruct textExtraStruct = (TextExtraStruct) obj;
                        int i5 = i3 - 1;
                        if (i5 < 0) {
                            end = 0;
                        } else {
                            end = ((TextExtraStruct) list.get(i5)).getEnd();
                            if (end >= 0) {
                            }
                            if (textExtraStruct.getStart() < 0 && textExtraStruct.getStart() < str.length()) {
                                String strSubstring = str.substring(textExtraStruct.getStart(), Math.min(str.length(), textExtraStruct.getEnd()));
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("<a class = \"tteditor-mention\" data-name = \" ");
                                String strSubstring2 = strSubstring.substring(1);
                                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                                sb2.append(strSubstring2);
                                sb2.append(" \" data-id=\"");
                                sb2.append(textExtraStruct.getUserId());
                                sb2.append("\" data-blank=\"true\">&nbsp;");
                                sb2.append(strSubstring);
                                sb2.append("&nbsp;</a>");
                                sb.append(StringBuilderCache.release(sb2));
                            }
                            i3 = i4;
                        }
                        if (end < str.length()) {
                            sb.append(str.subSequence(end, Math.min(str.length(), textExtraStruct.getStart())));
                        }
                        if (textExtraStruct.getStart() < 0) {
                        }
                        i3 = i4;
                    }
                    if (((TextExtraStruct) list.get(list.size() - 1)).getEnd() >= 0 && ((TextExtraStruct) list.get(list.size() - 1)).getEnd() < str.length()) {
                        sb.append(str.subSequence(((TextExtraStruct) list.get(list.size() - 1)).getEnd(), str.length()));
                    }
                    String string2 = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    strLIZ = LIZ(i2, string2);
                } else {
                    strLIZ = LIZ(i2, str);
                }
                if (strLIZ != null && strLIZ.length() != 0) {
                    if (i != 0) {
                        if (i == 1) {
                            string = C817760Vvn.LJ().getString(R.string.__res_0x7f117088, CreationEditQuickPublishText.INSTANCE.value());
                        }
                    } else {
                        string = C817760Vvn.LJ().getString(R.string.__res_0x7f117089, MomentStoryDisplayName.INSTANCE.getName());
                    }
                    Hive.INSTANCE.loadServiceByUser(IExternalService.class, "SignatureShareManager.jumpToShareSignature", new Function2<IExternalService, String, Unit>() { // from class: com.ss.android.ugc.aweme.profile.relation.SignatureShareManager$jumpToShareSignature$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(2);
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService, String str2) {
                            IExternalService loadServiceByUser = iExternalService;
                            String it = str2;
                            Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
                            Intrinsics.checkNotNullParameter(it, "it");
                            loadServiceByUser.composerService().startEditor(fragmentActivity, CreationDslKt.editor(new ALambdaS22S2000000_12(string, strLIZ, 19)), null, CreationDslKt.bizData(new ALambdaS27S0001000_12(i, 4)), null, null, CreationDslKt.callback(AFLambdaS365S0000000_12.get$arr$(610)));
                            return Unit.INSTANCE;
                        }
                    });
                }
            }
        }
    }
}
