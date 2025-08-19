package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.external.ScanResultCrop;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.model.EditScanModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T5V, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T5V {
    public static final void LIZ(EventMapBuilder eventMapBuilder, InterfaceC744940T3x provider) {
        EditScanModel editScanModelIs;
        String strJoinToString$default;
        String strJoinToString$default2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        Intrinsics.checkNotNullParameter(provider, "provider");
        String strJoinToString$default3 = null;
        if (provider.Zp() && (editScanModelIs = provider.is()) != null) {
            eventMapBuilder.appendParam("enter_from", editScanModelIs.getScanEnterFrom());
            eventMapBuilder.appendParam("scan_type", editScanModelIs.getScanType());
            List<ScanResultCrop> scanCrops = editScanModelIs.getScanCrops();
            if (scanCrops != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(scanCrops, 10));
                Iterator<T> it = scanCrops.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ScanResultCrop) it.next()).getSpecies());
                }
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default = null;
            }
            eventMapBuilder.appendParam("reality_type", strJoinToString$default);
            List<ScanResultCrop> scanCrops2 = editScanModelIs.getScanCrops();
            if (scanCrops2 != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(scanCrops2, 10));
                Iterator<T> it2 = scanCrops2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((ScanResultCrop) it2.next()).getLabel());
                }
                strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            } else {
                strJoinToString$default2 = null;
            }
            eventMapBuilder.appendParam("reality_tag_name", strJoinToString$default2);
            List<ScanResultCrop> scanCrops3 = editScanModelIs.getScanCrops();
            if (scanCrops3 != null) {
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(scanCrops3, 10));
                Iterator<T> it3 = scanCrops3.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(((ScanResultCrop) it3.next()).getId());
                }
                strJoinToString$default3 = CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            }
            eventMapBuilder.appendParam("reality_id", strJoinToString$default3);
        }
    }

    public static final void LIZIZ(VideoPublishEditModel videoPublishEditModel, EventMapBuilder eventMapBuilder) {
        EditScanModel editScanModel;
        String strJoinToString$default;
        String strJoinToString$default2;
        Intrinsics.checkNotNullParameter(eventMapBuilder, "<this>");
        if (videoPublishEditModel != null) {
            String strJoinToString$default3 = null;
            if (videoPublishEditModel.isScanObject() && (editScanModel = videoPublishEditModel.getEditScanModel()) != null) {
                eventMapBuilder.appendParam("enter_from", editScanModel.getScanEnterFrom());
                eventMapBuilder.appendParam("scan_type", editScanModel.getScanType());
                List<ScanResultCrop> scanCrops = editScanModel.getScanCrops();
                if (scanCrops != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(scanCrops, 10));
                    Iterator<T> it = scanCrops.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((ScanResultCrop) it.next()).getSpecies());
                    }
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                } else {
                    strJoinToString$default = null;
                }
                eventMapBuilder.appendParam("reality_type", strJoinToString$default);
                List<ScanResultCrop> scanCrops2 = editScanModel.getScanCrops();
                if (scanCrops2 != null) {
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(scanCrops2, 10));
                    Iterator<T> it2 = scanCrops2.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(((ScanResultCrop) it2.next()).getLabel());
                    }
                    strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                } else {
                    strJoinToString$default2 = null;
                }
                eventMapBuilder.appendParam("reality_tag_name", strJoinToString$default2);
                List<ScanResultCrop> scanCrops3 = editScanModel.getScanCrops();
                if (scanCrops3 != null) {
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(scanCrops3, 10));
                    Iterator<T> it3 = scanCrops3.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(((ScanResultCrop) it3.next()).getId());
                    }
                    strJoinToString$default3 = CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                }
                eventMapBuilder.appendParam("reality_id", strJoinToString$default3);
            }
        }
    }
}
