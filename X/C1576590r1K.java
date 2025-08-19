package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FastChatInfo;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.FixedChatSyncData;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.IQuickCommentShowWord;
import com.bytedance.android.livesdk.interactivity.quickcomment.QuickCommentShowWord;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0r1K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576590r1K implements InterfaceC1576150r0c {
    public final DataCenter LIZIZ;
    public final List<IQuickCommentShowWord> LIZJ;
    public final int LIZLLL;
    public final int LJ;

    @Override // X.InterfaceC1576150r0c
    public final int getDuration() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1576150r0c
    public final int getType() {
        return this.LJ;
    }

    @Override // X.InterfaceC1576150r0c
    public final List<IQuickCommentShowWord> getWords() {
        return this.LIZJ;
    }

    public final String LIZ() {
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1162204Zt<String> interfaceC1162204ZtKb;
        String value;
        IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
        if (iRoomContextService == null || (roomDataContext = iRoomContextService.getRoomDataContext(this.LIZIZ, 0L)) == null || (interfaceC1162204ZtKb = roomDataContext.kb()) == null || (value = interfaceC1162204ZtKb.getValue()) == null) {
            return "";
        }
        return value;
    }

    public C1576590r1K(FixedChatSyncData fixedSyncData, DataCenter dataCenter) {
        List<C2569609vP> list;
        String strReplace$default;
        boolean z;
        Intrinsics.checkNotNullParameter(fixedSyncData, "fixedSyncData");
        this.LIZIZ = dataCenter;
        this.LIZJ = new ArrayList();
        this.LIZLLL = 30;
        InterfaceC1576150r0c.LIZ.getClass();
        this.LJ = 3;
        FastChatInfo fastChatInfo = fixedSyncData.b;
        if (fastChatInfo != null && (list = fastChatInfo.c) != null) {
            ArrayList arrayList = new ArrayList();
            for (C2569609vP c2569609vP : list) {
                long j = c2569609vP.a;
                if (j == 1) {
                    strReplace$default = c2569609vP.b;
                } else if (j == 2) {
                    if (LIZ().length() == 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        ALogger.e("OGCFixedCommentShowEvent", "replace cityName null, skip");
                    } else {
                        String str = c2569609vP.b;
                        if (str != null) {
                            strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "%v", LIZ(), false, 4, (Object) null);
                        } else {
                            strReplace$default = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("replace cityName: result = ");
                        sb.append(strReplace$default);
                        ALogger.i("OGCFixedCommentShowEvent", StringBuilderCache.release(sb));
                    }
                } else {
                    strReplace$default = c2569609vP.b;
                }
                arrayList.add(new QuickCommentShowWord(strReplace$default == null ? "" : strReplace$default, this.LJ, fastChatInfo.b));
            }
            this.LIZJ.addAll(arrayList);
        }
    }
}
