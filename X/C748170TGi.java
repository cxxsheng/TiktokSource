package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shootmode.CameraShootMode;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.FlashMobInfoStruct;
import com.ss.ugc.aweme.PitayaRedPacketStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TGi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C748170TGi {
    public static final C748170TGi LIZ = new C748170TGi();

    public static void LIZ(InterfaceC744940T3x creationDataContainer) {
        boolean z;
        Intrinsics.checkNotNullParameter(creationDataContainer, "creationDataContainer");
        C743850Szs.LIZJ.LJIIJJI("InfiniCreateAwemeStickerUtils", "fillFlashMobRedPacketData");
        List<InteractStickerStruct> listLJIIIZ = C0TMS.LJIIIZ(creationDataContainer.mo15if(), InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLJIIIZ != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLJIIIZ) {
                InteractStickerStruct interactStickerStruct = (InteractStickerStruct) obj;
                if (interactStickerStruct.getType() == 24 && interactStickerStruct.flashMobInfo != null) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((InteractStickerStruct) it.next()).flashMobInfo);
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                FlashMobInfoStruct flashMobInfoStruct = (FlashMobInfoStruct) it2.next();
                C743850Szs c743850Szs = C743850Szs.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FlashMobInfoStruct != null: ");
                if (flashMobInfoStruct != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                c743850Szs.LJIIJJI("InfiniCreateAwemeStickerUtils", StringBuilderCache.release(sb));
                if (flashMobInfoStruct != null) {
                    PitayaRedPacketStruct pitayaRedPacketStruct = new PitayaRedPacketStruct();
                    pitayaRedPacketStruct.id = UUID.randomUUID().toString();
                    flashMobInfoStruct.pitayaRedPacketInfo = pitayaRedPacketStruct;
                }
            }
        }
    }

    public static void LIZLLL(InterfaceC744940T3x creationDataContainer, CreationData creationData) {
        String label;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(creationDataContainer, "creationDataContainer");
        CameraShootMode cameraShootMode = creationData.getShootModel().getCameraShootMode();
        if (cameraShootMode != null) {
            label = cameraShootMode.getLabel();
        } else {
            label = null;
        }
        String shootWay = creationData.getEditReportModel().getShootWay();
        InterfaceC748180TGj interfaceC748180TGjLJJJLL = C2268221DjV.LIZ().LJJJLL();
        if (creationDataContainer.isFromShoot() && !C1920960zyl.LIZ(creationData) && interfaceC748180TGjLJJJLL.LIZ(shootWay) && interfaceC748180TGjLJJJLL.LIZLLL(label)) {
            if (!interfaceC748180TGjLJJJLL.LIZJ() && Intrinsics.areEqual("direct_shoot", shootWay) && StringExtKt.isNotNullOrEmpty(creationData.getPassThroughData().getPlusIconType())) {
                return;
            }
            interfaceC748180TGjLJJJLL.LIZIZ(label);
        }
    }

    public static void LIZIZ(InterfaceC744940T3x creationDataContainer, CreationData creationData) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(creationDataContainer, "creationDataContainer");
        List<InteractStickerStruct> listLJIIIZ = C0TMS.LJIIIZ(creationDataContainer.mo15if(), InteractTrackPage.TRACK_PAGE_EDIT);
        if (listLJIIIZ == null) {
            listLJIIIZ = new ArrayList();
        }
        for (InteractStickerStruct interactStickerStruct : listLJIIIZ) {
            if (interactStickerStruct.isGlobalStickerStruct()) {
                interactStickerStruct.clipScope = 1;
            } else {
                interactStickerStruct.clipScope = 2;
            }
            Integer num = interactStickerStruct.imageIndex;
            if (num != null && (iIntValue = num.intValue()) >= 0 && iIntValue < creationData.getEditorData().getPackData().size()) {
                InfiniPackData infiniPackData = creationData.getEditorData().getPackData().get(iIntValue);
                int i = C0T7K.LIZ[infiniPackData.getMode().ordinal()];
                if (i != 1 && i != 2) {
                    if (i == 3) {
                        interactStickerStruct.clipKey = C0TGL.LIZ(infiniPackData).getUploadTosKey();
                    }
                } else {
                    interactStickerStruct.clipKey = C0TGL.LIZJ(infiniPackData).getVideoId();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003d A[Catch: all -> 0x006f, TryCatch #0 {all -> 0x006f, blocks: (B:9:0x0019, B:11:0x002e, B:13:0x0037, B:14:0x003d), top: B:20:0x0019 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.util.Map r4, X.C747260TCv r5) {
        /*
            java.lang.String r0 = "fieldMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r5 != 0) goto L8
            return
        L8:
            java.lang.String r0 = "anchor"
            java.lang.Object r3 = r4.get(r0)
            java.lang.String r3 = (java.lang.String) r3
            r1 = 0
            if (r3 == 0) goto L83
            int r0 = r3.length()
            if (r0 == 0) goto L83
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L6f
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "type"
            int r4 = r2.optInt(r0, r1)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r1 = "id"
            java.lang.String r0 = ""
            java.lang.String r3 = r2.optString(r1, r0)     // Catch: java.lang.Throwable -> L6f
            if (r4 != 0) goto L3d
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: java.lang.Throwable -> L6f
            int r0 = r3.length()     // Catch: java.lang.Throwable -> L6f
            if (r0 != 0) goto L3d
        L37:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L6f
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L6f
            goto L6e
        L3d:
            X.0T4U r2 = new X.0T4U     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = java.lang.String.valueOf(r4)     // Catch: java.lang.Throwable -> L6f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)     // Catch: java.lang.Throwable -> L6f
            r2.<init>(r0, r3)     // Catch: java.lang.Throwable -> L6f
            java.util.HashMap<java.lang.Object, java.lang.Object> r1 = r5.LIZ     // Catch: java.lang.Throwable -> L6f
            java.lang.Class<X.0T4U> r0 = X.C0T4U.class
            r1.put(r0, r2)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r2 = "FeedAnchorFramework"
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = "saveAnchorMobInfo, type: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L6f
            r1.append(r4)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = ", id: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L6f
            r1.append(r3)     // Catch: java.lang.Throwable -> L6f
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L6f
            com.ss.android.agilelogger.ALog.i(r2, r0)     // Catch: java.lang.Throwable -> L6f
            goto L37
        L6e:
            return
        L6f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.wa.inf.tas.com.InfiniCreateAwemeStickerUtils"
            java.lang.String r2 = "saveAnchorMobInfo"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        L83:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C748170TGi.LIZJ(java.util.Map, X.0TCv):void");
    }
}
