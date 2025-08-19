package X;

import android.content.Context;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.content.settings.PoiContentSetting;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentDraftHelper;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentImgKevaHelper;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageDownloadHelper;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS137S1100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0KLO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KLO extends AbstractC520090KLc implements StatefulMethod {
    public final AVPublishInfo LIZJ() {
        C0KLP c0klp;
        Object context = getContext();
        if (!(context instanceof C0KLP) || (c0klp = (C0KLP) context) == null) {
            return null;
        }
        return c0klp.N();
    }

    public final Context getContext() {
        ContextProviderFactory contextProviderFactory;
        Context context;
        XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
        if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (context = (Context) contextProviderFactory.provideInstance(Context.class)) != null) {
            return context;
        }
        XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
        if (contextProviderFactory3 == null) {
            return null;
        }
        return (Context) contextProviderFactory3.provideInstance(Context.class);
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        String strLIZ;
        InterfaceC520100KLd params = (InterfaceC520100KLd) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String strLIZ2 = C0KPX.LIZ(getContextProviderFactory());
        if (strLIZ2 == null) {
            strLIZ2 = "";
        }
        C520400KMh.LJFF(strLIZ2, params, null, null, 28);
        PoiContentSetting.LIZ.getClass();
        if (!PoiContentSetting.LIZJ()) {
            C520400KMh.LJFF(strLIZ2, params, null, "draft ability is invalid！", 16);
            CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "draft ability is invalid！", null, 4, null);
            return;
        }
        final String toCommentId = params.getToCommentId();
        if (toCommentId.length() == 0) {
            C520400KMh.LJFF(strLIZ2, params, null, "toCommentId is empty!", 16);
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "toCommentId is empty!", null, 4, null);
            return;
        }
        String action = params.getAction();
        if (action.length() == 0) {
            C520400KMh.LJFF(strLIZ2, params, null, "action is empty!", 16);
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "action is empty!", null, 4, null);
            return;
        }
        if (Intrinsics.areEqual(action, "delete")) {
            ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCommentDraftPictureMethod$deleteDraftById$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS137S1100000_12(toCommentId, this, 65));
                }
            });
            Context context = getContext();
            if (context != null) {
                Lazy lazy = PoiCommentDraftHelper.LIZ;
                PoiCommentDraftHelper.LIZJ(context, PoiImageDownloadHelper.LJFF(toCommentId));
            }
            C0KLU c0klu = (C0KLU) XBridgeKTXKt.createXModel(C0KLU.class);
            c0klu.setCode(1);
            C520400KMh.LJFF(strLIZ2, params, c0klu, null, 24);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, c0klu, null, 2, null);
            return;
        }
        if (Intrinsics.areEqual(action, "save")) {
            AVPublishInfo aVPublishInfoLIZJ = LIZJ();
            if (aVPublishInfoLIZJ == null) {
                C520400KMh.LJFF(strLIZ2, params, null, "publishInfo is null", 16);
                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, null, null, 6, null);
                return;
            }
            if (Intrinsics.areEqual(params.getUseOpenCreation(), Boolean.TRUE)) {
                CollectionsKt__MutableCollectionsKt.removeAll((List) aVPublishInfoLIZJ.getImageList(), (Function1) AFLambdaS365S0000000_12.get$arr$(564));
                List<C520490KMq> imageList = aVPublishInfoLIZJ.getImageList();
                if (!imageList.isEmpty() && !C520610KNc.LIZIZ() && (strLIZ = C0KPX.LIZ(getContextProviderFactory())) != null) {
                    final String strLJI = PoiImageDownloadHelper.LJI(strLIZ);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : imageList) {
                        String str = ((C520490KMq) obj).LIZJ;
                        if (str != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) strLJI, false, 2, (Object) null)) {
                            arrayList.add(obj);
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str2 = ((C520490KMq) it.next()).LIZJ;
                        if (str2 == null) {
                            str2 = "";
                        }
                        arrayList2.add(str2);
                    }
                    String strLJFF = PoiImageDownloadHelper.LJFF(toCommentId);
                    final ArrayList arrayList3 = new ArrayList();
                    PoiCommentDraftHelper.LIZ(arrayList2, strLJFF, new C0KLH() { // from class: X.0KLA
                        @Override // X.C0KLH
                        public final void onComplete() {
                            Context context2;
                            Object next;
                            AVPublishInfo aVPublishInfoLIZJ2 = this.LIZJ();
                            if (aVPublishInfoLIZJ2 == null || (context2 = this.getContext()) == null) {
                                return;
                            }
                            for (C430020Gmr c430020Gmr : arrayList3) {
                                Iterator<T> it2 = aVPublishInfoLIZJ2.getImageList().iterator();
                                while (true) {
                                    if (it2.hasNext()) {
                                        next = it2.next();
                                        if (Intrinsics.areEqual(((C520490KMq) next).LIZJ, c430020Gmr.LIZ)) {
                                            break;
                                        }
                                    } else {
                                        next = null;
                                        break;
                                    }
                                }
                                C520490KMq c520490KMq = (C520490KMq) next;
                                if (c520490KMq != null) {
                                    c520490KMq.LIZJ = c430020Gmr.LIZLLL;
                                }
                            }
                            PoiCommentImgKevaHelper.LIZ(aVPublishInfoLIZJ2);
                            Lazy lazy2 = PoiCommentDraftHelper.LIZ;
                            PoiCommentDraftHelper.LIZJ(context2, strLJI);
                        }

                        @Override // X.C0KLH
                        public final void LIZ(C430020Gmr result) {
                            Intrinsics.checkNotNullParameter(result, "result");
                            if (result.LIZJ < 0) {
                                return;
                            }
                            arrayList3.add(result);
                        }
                    });
                }
            }
            PoiContentSetting.LIZ.getClass();
            if (!PoiContentSetting.LIZIZ()) {
                final String creationId = aVPublishInfoLIZJ.getCreationId();
                ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiCommentDraftPictureMethod$saveDraftById$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new ALambdaS137S1100000_12(creationId, this, 66));
                    }
                });
            }
            PoiCommentImgKevaHelper.LIZ(aVPublishInfoLIZJ);
            C0KLU c0klu2 = (C0KLU) XBridgeKTXKt.createXModel(C0KLU.class);
            c0klu2.setCode(1);
            C520400KMh.LJFF(strLIZ2, params, c0klu2, null, 24);
            CompletionBlock.DefaultImpls.onSuccess$default(callback, c0klu2, null, 2, null);
            return;
        }
        C520400KMh.LJFF(strLIZ2, params, null, "action is invalid!", 16);
        CompletionBlock.DefaultImpls.onFailure$default(callback, -3, "action is invalid!", null, 4, null);
    }

    public static void LIZLLL(int i, String str, String str2, boolean z) {
        C1002310c54.LIZJ("poi_comment_draft_pic_action", MapsKt__MapsKt.mapOf(TuplesKt.to("update_status", C427220GiL.LIZ(z)), TuplesKt.to("action_type", "delete"), TuplesKt.to("pic_count", String.valueOf(i)), TuplesKt.to("music_id", str2), TuplesKt.to("comment_id", str)));
    }
}
