package X;

import android.content.Context;
import com.ss.android.ugc.aweme.im.format.model.FormatRoom;
import com.ss.android.ugc.aweme.im.format.model.Owner;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uQR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1707480uQR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(C1707490uQS guidanceData, C1711350uWg c1711350uWg) {
        FormatRoom value;
        String value2;
        Long value3;
        InterfaceC1702306eo<Long> interfaceC1702306eoJl1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtIl1;
        FormatRoom.FormatUser formatInfo;
        Owner owner;
        InterfaceC1702306eo<String> interfaceC1702306eoGl1;
        String value4;
        InterfaceC1702306eo<String> interfaceC1702306eoFl1;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        Intrinsics.checkNotNullParameter(guidanceData, "guidanceData");
        Long value5 = null;
        if (c1711350uWg != null && (interfaceC1162704ZyKl1 = c1711350uWg.kl1()) != null) {
            value = interfaceC1162704ZyKl1.getValue();
        } else {
            value = null;
        }
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        String str = "";
        if (c1711350uWg == null || (interfaceC1702306eoFl1 = c1711350uWg.fl1()) == null || (value2 = interfaceC1702306eoFl1.getValue()) == null) {
            value2 = "";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("enter_from", value2);
        if (c1711350uWg != null && (interfaceC1702306eoGl1 = c1711350uWg.gl1()) != null && (value4 = interfaceC1702306eoGl1.getValue()) != null) {
            str = value4;
        }
        c1849320y7D.LJJIFFI("enter_method", str);
        if (value != null && (owner = value.getOwner()) != null) {
            value3 = Long.valueOf(owner.getUserId());
        } else if (c1711350uWg != null && (interfaceC1702306eoJl1 = c1711350uWg.jl1()) != null) {
            value3 = interfaceC1702306eoJl1.getValue();
        } else {
            value3 = null;
        }
        c1849320y7D.LJJIFFI("format_owner_id", String.valueOf(value3));
        if (value != null && (formatInfo = value.getFormatInfo()) != null) {
            value5 = Long.valueOf(formatInfo.getFormatId());
        } else if (c1711350uWg != null && (interfaceC1162204ZtIl1 = c1711350uWg.il1()) != null) {
            value5 = interfaceC1162204ZtIl1.getValue();
        }
        c1849320y7D.LJJIFFI("format_id", String.valueOf(value5));
        c1849320y7D.LJJIFFI("biz_id", guidanceData.LJI);
        c1849320y7D.LJJIFFI("entrance_name", "message_sug");
        c1849320y7D.LJJIFFI("item_id", guidanceData.LJ);
        c1849320y7D.LJJIFFI("content_cluster_task_id", guidanceData.LJFF);
        C1866710yZG.LJFF("format_content_respond_entrance_show", c1849320y7D.builder());
    }

    public static void LIZ(C1707490uQS guidanceData, C1711350uWg c1711350uWg, Context context) {
        FormatRoom value;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtIl1;
        String value2;
        InterfaceC1702306eo<String> interfaceC1702306eoGl1;
        String value3;
        InterfaceC1702306eo<String> interfaceC1702306eoFl1;
        FormatRoom.FormatUser formatInfo;
        InterfaceC1162704Zy<FormatRoom> interfaceC1162704ZyKl1;
        Intrinsics.checkNotNullParameter(guidanceData, "guidanceData");
        Intrinsics.checkNotNullParameter(context, "context");
        Long value4 = null;
        if (c1711350uWg != null && (interfaceC1162704ZyKl1 = c1711350uWg.kl1()) != null) {
            value = interfaceC1162704ZyKl1.getValue();
        } else {
            value = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("content_cluster_task_id", guidanceData.LJFF);
        linkedHashMap.put("biz_id", guidanceData.LJI);
        linkedHashMap.put("item_id", guidanceData.LJ);
        linkedHashMap.put("entrance_name", "message_sug");
        if (value != null && (formatInfo = value.getFormatInfo()) != null) {
            value4 = Long.valueOf(formatInfo.getFormatId());
        } else if (c1711350uWg != null && (interfaceC1162204ZtIl1 = c1711350uWg.il1()) != null) {
            value4 = interfaceC1162204ZtIl1.getValue();
        }
        linkedHashMap.put("format_id", String.valueOf(value4));
        String str = "";
        if (c1711350uWg == null || (interfaceC1702306eoFl1 = c1711350uWg.fl1()) == null || (value2 = interfaceC1702306eoFl1.getValue()) == null) {
            value2 = "";
        }
        linkedHashMap.put("enter_from", value2);
        if (c1711350uWg != null && (interfaceC1702306eoGl1 = c1711350uWg.gl1()) != null && (value3 = interfaceC1702306eoGl1.getValue()) != null) {
            str = value3;
        }
        linkedHashMap.put("enter_method", str);
        C1754270vdu.LJ().openSugPage(context, linkedHashMap);
    }
}
