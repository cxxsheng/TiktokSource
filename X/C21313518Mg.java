package X;

import Y.AConsumerS131S0100000_44;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.serialize.SerializeUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.uploader.ttupload.BDUploadController;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.streak.net.StreakApi;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakScreenShotUploadRetrySettings;
import com.ss.android.ugc.aweme.im.streak.settings.IMStreakWidgetRetrySettings;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS267S0300000_44;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.18Mg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21313518Mg {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        Lazy lazy = IMStreakScreenShotUploadRetrySettings.LIZIZ;
        LIZ = ((C1919500zwP) lazy.getValue()).LIZJ();
        LIZIZ = ((C1919500zwP) lazy.getValue()).LIZ();
    }

    public static void LIZ(int i, String str, String str2) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJIL(i, "stage");
        if (str2 != null) {
            c1849320y7D.LJJIFFI(PushMessageHelper.ERROR_MESSAGE, str2);
        }
        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, str);
        C1866710yZG.LJFF("im_save_base64_event", c1849320y7D.builder());
    }

    public static void LIZJ(final List list, final C18I4 c18i4, final CompletionBlock completionBlock, final int i) {
        BDUploadController bDUploadController = new BDUploadController();
        final Ref.IntRef intRef = new Ref.IntRef();
        final ArrayList arrayList = new ArrayList();
        bDUploadController.LJI(list, 0, new C1744840vOh(null, 31), new C1744940vOr(0), new InterfaceC21443818pF() { // from class: X.18Mj
            @Override // X.InterfaceC558370LoO
            public final void LIZIZ(double d) {
            }

            @Override // X.InterfaceC21443818pF
            public final void LJFF() throws NumberFormatException {
                if (C21313518Mg.LIZIZ) {
                    if (i < C21313518Mg.LIZ && arrayList.size() != list.size()) {
                        C21313518Mg.LIZJ(list, c18i4, completionBlock, i + 1);
                        String scene = c18i4.getScene();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onAllComplete retryCount is ");
                        sb.append(i);
                        C21313518Mg.LIZ(7, scene, StringBuilderCache.release(sb));
                        return;
                    }
                    C21313518Mg.LIZIZ(arrayList, list, c18i4, completionBlock);
                    return;
                }
                C21313518Mg.LIZIZ(arrayList, list, c18i4, completionBlock);
            }

            @Override // X.InterfaceC558370LoO
            public final void LIZJ(C558620Lon c558620Lon) {
                String string;
                if (IMStreakWidgetRetrySettings.LIZ().LIZ() && i < IMStreakWidgetRetrySettings.LIZ().LIZJ()) {
                    int i2 = C21313518Mg.LIZ;
                    C21313518Mg.LIZJ(list, c18i4, completionBlock, i + 1);
                    String scene = c18i4.getScene();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onError retryCount is ");
                    sb.append(i);
                    C21313518Mg.LIZ(7, scene, StringBuilderCache.release(sb));
                    return;
                }
                CompletionBlock<C18I2> completionBlock2 = completionBlock;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("upload error ");
                if (c558620Lon != null) {
                    string = c558620Lon.toString();
                } else {
                    string = null;
                }
                sb2.append(string);
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock2, 0, StringBuilderCache.release(sb2), null, 4, null);
                for (String str : list) {
                    int i3 = C21313518Mg.LIZ;
                    File file = new File(str);
                    if (file.exists()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    }
                }
            }

            @Override // X.InterfaceC21443818pF
            public final void LJIJI(int i2, UrlModel urlModel, String str) {
                int i3;
                String strSubstring;
                intRef.element++;
                String uri = urlModel.getUri();
                if (uri != null && C1748690vUu.LIZ(uri)) {
                    ArrayList<AnonymousClass0320> arrayList2 = arrayList;
                    int i4 = C21313518Mg.LIZ;
                    String str2 = "";
                    if (str == null) {
                        strSubstring = "";
                    } else {
                        int length = str.length();
                        int i5 = 0;
                        while (true) {
                            i3 = -1;
                            if (i5 < length) {
                                if (str.charAt(i5) == '[') {
                                    break;
                                } else {
                                    i5++;
                                }
                            } else {
                                i5 = -1;
                                break;
                            }
                        }
                        int length2 = str.length() - 1;
                        if (length2 >= 0) {
                            while (true) {
                                int i6 = length2 - 1;
                                if (str.charAt(length2) == ']') {
                                    i3 = length2;
                                    break;
                                } else if (i6 < 0) {
                                    break;
                                } else {
                                    length2 = i6;
                                }
                            }
                        }
                        strSubstring = str.substring(i5 + 1, i3);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    }
                    String uri2 = urlModel.getUri();
                    if (uri2 != null) {
                        str2 = uri2;
                    }
                    arrayList2.add(new AnonymousClass0320(strSubstring, str2, ""));
                }
            }
        });
    }

    public static void LIZIZ(ArrayList arrayList, List list, C18I4 c18i4, CompletionBlock completionBlock) throws NumberFormatException {
        Integer numValueOf;
        if (arrayList.size() == list.size()) {
            String conversationShortId = c18i4.getConversationShortId();
            if (conversationShortId != null) {
                Long.parseLong(conversationShortId);
            }
            Number petId = c18i4.getPetId();
            if (petId != null) {
                numValueOf = Integer.valueOf(petId.intValue());
            } else {
                numValueOf = null;
            }
            String version = c18i4.getVersion();
            if (arrayList.isEmpty()) {
                CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "params is invalid", null, 4, null);
            } else {
                try {
                    JsonObject jsonObject = new JsonObject();
                    jsonObject.addProperty("conv_short_id", c18i4.getConversationShortId());
                    jsonObject.addProperty(Scene.SCENE_SERVICE, c18i4.getScene());
                    jsonObject.addProperty("pet_elf_id", numValueOf);
                    jsonObject.addProperty("version", version);
                    JsonArray jsonArray = new JsonArray();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(SerializeUtilKt.toJsonTree((AnonymousClass0320) it.next()));
                    }
                    Iterator it2 = arrayList2.iterator();
                    while (it2.hasNext()) {
                        jsonArray.add((JsonElement) it2.next());
                    }
                    jsonObject.add("urls", jsonArray);
                    Map<String, Object> requestParams = c18i4.getRequestParams();
                    if (requestParams != null) {
                        for (Map.Entry<String, Object> entry : requestParams.entrySet()) {
                            jsonObject.add(entry.getKey(), SerializeUtilKt.toJsonTree(entry.getValue()));
                        }
                    }
                    IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("save screen shot: ");
                    sb.append(jsonObject);
                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                    StreakApi.LIZ.getClass();
                    StreakApi.Companion.LIZIZ.getValue().saveStreakPetScreenshotImage(jsonObject).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS131S0100000_44((Function1) new ALambdaS267S0300000_44(completionBlock, (CompletionBlock<C18I2>) c18i4, (C18I4) arrayList, (ArrayList<AnonymousClass0320>) 16), 56), new AConsumerS131S0100000_44((Function1) new ALambdaS517S0200000_44(c18i4, (C18I4) completionBlock, (CompletionBlock<C18I2>) 37), 56));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.ut.StreakSaveScreenShotAndUploadUtils", "uploadImageToServer", "java/lang/Exception", ProfileManager.VERSION);
                    CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, "request body generate failed", null, 4, null);
                    IMModuleTag iMModuleTag2 = IMModuleTag.STREAK_PET;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("save screen shot error: ");
                    sb2.append(e.getMessage());
                    IMLog2.LIZJ(iMModuleTag2, StringBuilderCache.release(sb2));
                }
            }
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                File file = new File((String) it3.next());
                if (file.exists()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                }
            }
            return;
        }
        LIZ(4, c18i4.getScene(), "upload error imageList size is empty");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("upload error completeCount is ");
        sb3.append(arrayList.size());
        CompletionBlock.DefaultImpls.onFailure$default(completionBlock, 0, StringBuilderCache.release(sb3), null, 4, null);
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            File file2 = new File((String) it4.next());
            if (file2.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
            }
        }
    }
}
