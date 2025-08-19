package X;

import Y.AObjectS15S0000000_5;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IBattleRivalTagFlexImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0AWv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268340AWv {
    public static final /* synthetic */ C268340AWv LIZ = new C268340AWv();
    public static final C21247917yk LIZIZ;
    public static final C21247917yk LIZJ;
    public static final C21247917yk LIZLLL;
    public static final C21247917yk LJ;
    public static final C21247917yk LJFF;
    public static final C21247917yk LJI;
    public static final C21247817yj LJII;

    public static C21247817yj LIZ() {
        return LJII;
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("bg_image", 1, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(553));
        LIZIZ = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("icon_image", 2, new C21247617yh("webcast.data.Image"), new AObjectS15S0000000_5(571));
        LIZJ = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk(MiPushMessage.KEY_CONTENT, 3, c260390A2g, null);
        LIZLLL = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("font_color", 4, c260390A2g, null);
        LJ = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("tag_type", 5, C260330A2a.LIZJ, null);
        LJFF = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("tag_desc", 6, c260390A2g, null);
        LJI = c21247917yk6;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk5, c21247917yk6, c21247917yk2, c21247917yk, c21247917yk3};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(IBattleRivalTagFlexImpl.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.BattleRivalTag");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 6);
        LJII = new C21247817yj(IBattleRivalTagFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    public static void LIZIZ(List tags, Map extra) {
        String str;
        Intrinsics.checkNotNullParameter(tags, "tags");
        Intrinsics.checkNotNullParameter(extra, "extra");
        int size = 2;
        if (tags.size() < 2) {
            size = tags.size();
        }
        int i = 0;
        while (i < size) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tag");
            int i2 = i + 1;
            sb.append(i2);
            sb.append("_type");
            String strRelease = StringBuilderCache.release(sb);
            IBattleRivalTag iBattleRivalTag = (IBattleRivalTag) tags.get(i);
            Intrinsics.checkNotNullParameter(iBattleRivalTag, "<this>");
            int tagType = iBattleRivalTag.getTagType();
            if (tagType == IBattleRivalTag.TagType.TypeRank.ordinal()) {
                str = "list_rank";
            } else if (tagType == IBattleRivalTag.TagType.TypeFollow.ordinal()) {
                str = "relation";
            } else if (tagType == IBattleRivalTag.TagType.TypeRoomContent.ordinal()) {
                str = "room_content";
            } else {
                str = "room_attribute";
            }
            extra.put(strRelease, str);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tag");
            sb2.append(i2);
            sb2.append("_content");
            String strRelease2 = StringBuilderCache.release(sb2);
            String content = ((IBattleRivalTag) tags.get(i)).getContent();
            content.toString();
            extra.put(strRelease2, content);
            i = i2;
        }
    }
}
