package X;

import Y.ACallableS135S0200000_42;
import Y.ACallableS25S1100000_42;
import Y.ACallableS34S1200000_42;
import Y.AConsumerS95S0100000_7;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.android.ec.model.response.PromotionProductCommentAppendDTO;
import com.bytedance.android.ec.model.response.PromotionProductCommentPhotoDTO;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentLogParams;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentNodeVO;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentParams;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15UM, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15UM {
    public static final C15UM LIZ = new C15UM();

    public static String LIZ(long j) {
        return j == 0 ? "neutral" : j == 1 ? "positive" : j == -1 ? "negative" : "";
    }

    public static void LJIILJJIL(Context context, String commentSwitchType) {
        Intrinsics.checkNotNullParameter(commentSwitchType, "commentSwitchType");
        C20570015Uh c20570015Uh = new C20570015Uh();
        c20570015Uh.a = commentSwitchType;
        C0DMV.LIZIZ(c20570015Uh, context, null);
    }

    public static void LJIILIIL(Context context, String shrinkNum) {
        Intrinsics.checkNotNullParameter(shrinkNum, "shrinkNum");
        C20569815Uf c20569815Uf = new C20569815Uf();
        c20569815Uf.a = ProfileManager.VERSION;
        c20569815Uf.b = shrinkNum;
        C0DMN.LIZ.getClass();
        String str = C0DMN.LIZIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c20569815Uf.c = str;
        C0DMV.LIZIZ(c20569815Uf, context, null);
    }

    public static void LJIILL(Context context, String commentSwitchType) {
        Intrinsics.checkNotNullParameter(commentSwitchType, "commentSwitchType");
        C344460DVp.LIZ.getClass();
        if (!C344460DVp.LIZJ) {
            C20570115Ui c20570115Ui = new C20570115Ui();
            c20570115Ui.a = commentSwitchType;
            C0DMV.LIZIZ(c20570115Ui, context, null);
            return;
        }
        Single.fromCallable(new ACallableS25S1100000_42(context, commentSwitchType, 5)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(65), 108), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(66), 108));
    }

    public static void LJIIZILJ(Context context, C15UZ commentInfo) {
        Intrinsics.checkNotNullParameter(commentInfo, "commentInfo");
        Single.fromCallable(new ACallableS135S0200000_42(context, commentInfo, 7)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(65), 108), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(66), 108));
    }

    public static void LJIIJJI(int i, Context context, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        C20570315Uk c20570315Uk = new C20570315Uk();
        c20570315Uk.a = i;
        c20570315Uk.b = errorMsg;
        C0DMV.LIZIZ(c20570315Uk, context, null);
    }

    public static void LJIJI(Context context, String eventName, Map logMap) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C20569715Ue c20569715Ue = new C20569715Ue(eventName);
        c20569715Ue.a = "comment_card";
        c20569715Ue.appendParam(logMap);
        C0DMV.LIZIZ(c20569715Ue, context, null);
    }

    public static void LJIIIIZZ(Context context, CommentParams commentParams, String isShowSku) {
        String productId;
        Intrinsics.checkNotNullParameter(isShowSku, "isShowSku");
        C15UK c15uk = new C15UK();
        c15uk.c = isShowSku;
        C0DMN.LIZ.getClass();
        c15uk.a = C0DMN.LIZIZ;
        if (commentParams != null) {
            productId = commentParams.getProductId();
        } else {
            productId = null;
        }
        c15uk.b = productId;
        C0DMV.LIZIZ(c15uk, context, null);
    }

    public static void LJIIJ(Context context, String str, boolean z) {
        String str2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (z) {
            str2 = "comment_to_top_btn_show";
        } else {
            str2 = "comment_to_top_btn_click";
        }
        C20570215Uj c20570215Uj = new C20570215Uj(str2);
        if (str == null) {
            str = "";
        }
        c20570215Uj.a = str;
        C0DMN.LIZ.getClass();
        String str3 = C0DMN.LIZIZ;
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        c20570215Uj.b = str3;
        C0DMV.LIZIZ(c20570215Uj, context, null);
    }

    public static void LJJI(Context context, String moduleType, String shrinkNum) {
        Intrinsics.checkNotNullParameter(moduleType, "moduleType");
        Intrinsics.checkNotNullParameter(shrinkNum, "shrinkNum");
        C20569615Ud c20569615Ud = new C20569615Ud();
        c20569615Ud.d = shrinkNum;
        c20569615Ud.c = moduleType;
        C0DMN.LIZ.getClass();
        String str = C0DMN.LIZIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c20569615Ud.a = str;
        C0DMV.LIZIZ(c20569615Ud, context, null);
    }

    public static void LJII(Context context, CommentParams commentParams, String eventName) {
        String productId;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C20569915Ug c20569915Ug = new C20569915Ug(eventName);
            C0DMN.LIZ.getClass();
            c20569915Ug.a = C0DMN.LIZIZ;
            if (commentParams != null) {
                productId = commentParams.getProductId();
            } else {
                productId = null;
            }
            c20569915Ug.b = productId;
            C0DMV.LIZIZ(c20569915Ug, context, null);
            return;
        }
        Single.fromCallable(new ACallableS34S1200000_42(context, eventName, commentParams, 2)).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(65), 108), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(66), 108));
    }

    public static void LIZJ(final long j, final Context context, final Map map) {
        String string;
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C20568915Tw c20568915Tw = new C20568915Tw();
            c20568915Tw.k = String.valueOf(SystemClock.uptimeMillis() - j);
            c20568915Tw.f4178m = C20568915Tw.p;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    Object key = entry.getKey();
                    if ((key instanceof String) && ((CharSequence) key).length() > 0) {
                        String str = (String) key;
                        Object value = entry.getValue();
                        if (value == null || (string = value.toString()) == null) {
                            string = "";
                        }
                        c20568915Tw.appendParam(str, string);
                    }
                }
            }
            C0DMV.LIZIZ(c20568915Tw, context, null);
            return;
        }
        Single.fromCallable(new Callable() { // from class: X.15Tx
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String string2;
                C20568915Tw c20568915Tw2 = new C20568915Tw();
                c20568915Tw2.k = String.valueOf(SystemClock.uptimeMillis() - j);
                c20568915Tw2.f4178m = C20568915Tw.p;
                Map map2 = map;
                if (map2 != null) {
                    for (Map.Entry entry2 : map2.entrySet()) {
                        Object key2 = entry2.getKey();
                        if ((key2 instanceof String) && ((CharSequence) key2).length() > 0) {
                            String str2 = (String) key2;
                            Object value2 = entry2.getValue();
                            if (value2 == null || (string2 = value2.toString()) == null) {
                                string2 = "";
                            }
                            c20568915Tw2.appendParam(str2, string2);
                        }
                    }
                }
                C0DMV.LIZ(c20568915Tw2, context);
                c20568915Tw2.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c20568915Tw2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c20568915Tw2;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(65), 108), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(66), 108));
    }

    public static void LJFF(CommentParams commentParams, String clickArea, String confirmStatus, Context context) {
        String productId;
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        Intrinsics.checkNotNullParameter(confirmStatus, "confirmStatus");
        C20569415Ub c20569415Ub = new C20569415Ub();
        C0DMN.LIZ.getClass();
        c20569415Ub.a = C0DMN.LIZIZ;
        if (commentParams != null) {
            productId = commentParams.getProductId();
        } else {
            productId = null;
        }
        c20569415Ub.b = productId;
        c20569415Ub.d = confirmStatus;
        c20569415Ub.c = clickArea;
        C0DMV.LIZIZ(c20569415Ub, context, null);
    }

    public static void LIZIZ(CommentNodeVO item, Context context, String commentSwitchType, boolean z) {
        String str;
        int size;
        String str2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(commentSwitchType, "commentSwitchType");
        C15UQ c15uq = new C15UQ();
        c15uq.k = C15UQ.u;
        c15uq.f4183m = String.valueOf(item.getId());
        if (item.getLiked()) {
            str = "like";
        } else {
            str = "cancel";
        }
        c15uq.n = str;
        List<PromotionProductCommentAppendDTO> appendComment = item.getAppendComment();
        if (appendComment != null) {
            size = appendComment.size();
        } else {
            size = 0;
        }
        String str3 = ProfileManager.VERSION;
        if (size <= 0) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        c15uq.p = str2;
        c15uq.q = commentSwitchType;
        if (!z) {
            str3 = "0";
        }
        c15uq.r = str3;
        C0DMN.LIZ.getClass();
        String str4 = C0DMN.LIZIZ;
        Intrinsics.checkNotNullParameter(str4, "<set-?>");
        c15uq.s = str4;
        c15uq.f4184t = GeckoXAdapter.INVALID_BUCKET_ID;
        C0DMV.LIZIZ(c15uq, context, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"comment_module", "with_same_comment"}));
    }

    public static void LIZLLL(final Context context, final Integer num, final String eventName, final boolean z) {
        String string;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C20569515Uc c20569515Uc = new C20569515Uc(eventName);
            c20569515Uc.b = z;
            if (num != null) {
                string = num.toString();
            } else {
                string = null;
            }
            c20569515Uc.a = string;
            C0DMV.LIZIZ(c20569515Uc, context, null);
            return;
        }
        Single.fromCallable(new Callable() { // from class: X.15UY
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String string2;
                C20569515Uc c20569515Uc2 = new C20569515Uc(eventName);
                c20569515Uc2.b = z;
                Integer num2 = num;
                if (num2 != null) {
                    string2 = num2.toString();
                } else {
                    string2 = null;
                }
                c20569515Uc2.a = string2;
                C0DMV.LIZ(c20569515Uc2, context);
                c20569515Uc2.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c20569515Uc2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c20569515Uc2;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(65), 108), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(66), 108));
    }

    public static void LJIIIZ(CommentNodeVO item, CommentParams commentParams, Context context, String clickArea) {
        boolean z;
        String productId;
        String str;
        Integer numValueOf;
        Object next;
        String tagLabelName;
        CommentLogParams logParams;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(clickArea, "clickArea");
        List<C359090Dvk> tagsInfo = item.getTagsInfo();
        int iValueOf = 0;
        if (tagsInfo == null || ((tagsInfo instanceof Collection) && tagsInfo.isEmpty())) {
            z = false;
        } else {
            Iterator<T> it = tagsInfo.iterator();
            while (it.hasNext()) {
                String str2 = ((C359090Dvk) it.next()).LIZ;
                z = true;
                if (str2 != null && Long.parseLong(str2) == 1) {
                    break;
                }
            }
            z = false;
        }
        C15UO c15uo = new C15UO();
        if (commentParams != null) {
            productId = commentParams.getProductId();
        } else {
            productId = null;
        }
        c15uo.a = productId;
        String strValueOf = String.valueOf(item.getId());
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c15uo.c = strValueOf;
        String strValueOf2 = String.valueOf(item.getCommentRank());
        Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
        c15uo.d = strValueOf2;
        List<PromotionProductCommentAppendDTO> appendComment = item.getAppendComment();
        if (appendComment != null && appendComment.size() > 0) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c15uo.j = str;
        if (z) {
            if (commentParams == null || (logParams = commentParams.getLogParams()) == null || (tagLabelName = logParams.getTagLabelName()) == null) {
                tagLabelName = "";
            }
            c15uo.g = C335970CzY.LIZ(tagLabelName);
        }
        List<C359090Dvk> tagsInfo2 = item.getTagsInfo();
        if (tagsInfo2 != null) {
            Iterator<T> it2 = tagsInfo2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (Intrinsics.areEqual(((C359090Dvk) next).LIZ, "2")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C359090Dvk c359090Dvk = (C359090Dvk) next;
            if (c359090Dvk != null) {
                String strValueOf3 = String.valueOf(c359090Dvk.LIZIZ);
                Intrinsics.checkNotNullParameter(strValueOf3, "<set-?>");
                c15uo.k = strValueOf3;
            }
        }
        Map<String, String> logMap = item.getLogMap();
        if (logMap != null) {
            c15uo.appendParam(logMap);
        }
        List<PromotionVideoInfo> videoInfo = item.getVideoInfo();
        if (videoInfo != null) {
            numValueOf = Integer.valueOf(videoInfo.size());
        } else {
            numValueOf = 0;
        }
        c15uo.f4181m = numValueOf;
        List<PromotionProductCommentPhotoDTO> imagesInfos = item.getImagesInfos();
        if (imagesInfos != null) {
            iValueOf = Integer.valueOf(imagesInfos.size());
        }
        c15uo.l = iValueOf;
        C0DMN.LIZ.getClass();
        String str3 = C0DMN.LIZIZ;
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        c15uo.n = str3;
        c15uo.o = GeckoXAdapter.INVALID_BUCKET_ID;
        String strLIZ = C359200Dvv.LIZ(item);
        Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
        c15uo.p = strLIZ;
        String strLIZJ = C359200Dvv.LIZJ(item);
        Intrinsics.checkNotNullParameter(strLIZJ, "<set-?>");
        c15uo.q = strLIZJ;
        String strLIZIZ = C359200Dvv.LIZIZ(item);
        Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
        c15uo.r = strLIZIZ;
        c15uo.s = clickArea;
        String strValueOf4 = String.valueOf(item.getLowQualityType());
        Intrinsics.checkNotNullParameter(strValueOf4, "<set-?>");
        c15uo.f4182t = strValueOf4;
        C0DMV.LIZIZ(c15uo, context, null);
    }

    public static void LJI(final Context context, final boolean z, final int i, final int i2, final String str) {
        int i3;
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C20567015Td c20567015Td = new C20567015Td();
            c20567015Td.c = str;
            if (z) {
                i3 = 1;
            } else {
                i3 = 0;
            }
            c20567015Td.e = Integer.valueOf(i3);
            c20567015Td.f = Integer.valueOf(i);
            c20567015Td.g = Integer.valueOf(i2);
            C0DMV.LIZIZ(c20567015Td, context, null);
            return;
        }
        Single.fromCallable(new Callable() { // from class: X.15Tu
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C20567015Td c20567015Td2 = new C20567015Td();
                c20567015Td2.c = str;
                c20567015Td2.e = Integer.valueOf(z ? 1 : 0);
                c20567015Td2.f = Integer.valueOf(i);
                c20567015Td2.g = Integer.valueOf(i2);
                C0DMV.LIZ(c20567015Td2, context);
                c20567015Td2.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c20567015Td2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c20567015Td2;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(65), 108), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(66), 108));
    }

    public static void LJ(final String eventName, final String str, final Long l, final Integer num, final Context context, final Map map) {
        String string;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C20569315Ua c20569315Ua = new C20569315Ua(eventName);
            c20569315Ua.a = str;
            String string2 = null;
            if (l != null) {
                string = l.toString();
            } else {
                string = null;
            }
            c20569315Ua.b = string;
            if (num != null) {
                string2 = num.toString();
            }
            c20569315Ua.c = string2;
            if (map != null && !map.isEmpty()) {
                c20569315Ua.appendParam(map);
            }
            C0DMV.LIZIZ(c20569315Ua, context, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"tab_id", "tab_name", "tab_order", "tab_num"}));
            return;
        }
        Single.fromCallable(new Callable() { // from class: X.15UU
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String string3;
                C20569315Ua c20569315Ua2 = new C20569315Ua(eventName);
                c20569315Ua2.a = str;
                Long l2 = l;
                String string4 = null;
                if (l2 != null) {
                    string3 = l2.toString();
                } else {
                    string3 = null;
                }
                c20569315Ua2.b = string3;
                Integer num2 = num;
                if (num2 != null) {
                    string4 = num2.toString();
                }
                c20569315Ua2.c = string4;
                Map map2 = map;
                if (map2 != null && !map2.isEmpty()) {
                    c20569315Ua2.appendParam(map);
                }
                C0DMV.LIZ(c20569315Ua2, context);
                c20569315Ua2.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c20569315Ua2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c20569315Ua2;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(65), 108), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(66), 108));
    }

    public static void LJIJ(int i, int i2, int i3, CommentNodeVO commentNodeVO, String commentSwitchType, Context context) {
        String str;
        int iValueOf;
        int iValueOf2;
        Object next;
        Intrinsics.checkNotNullParameter(commentNodeVO, "commentNodeVO");
        Intrinsics.checkNotNullParameter(commentSwitchType, "commentSwitchType");
        C15UV c15uv = new C15UV();
        if (i == 1) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "picture";
        }
        c15uv.a = str;
        c15uv.b = String.valueOf(commentNodeVO.getId());
        c15uv.c = Integer.valueOf(i2);
        c15uv.f = Integer.valueOf(i3);
        List<PromotionVideoInfo> videoInfo = commentNodeVO.getVideoInfo();
        if (videoInfo != null) {
            iValueOf = Integer.valueOf(videoInfo.size());
        } else {
            iValueOf = 0;
        }
        c15uv.e = iValueOf;
        List<PromotionProductCommentPhotoDTO> imagesInfos = commentNodeVO.getImagesInfos();
        if (imagesInfos != null) {
            iValueOf2 = Integer.valueOf(imagesInfos.size());
        } else {
            iValueOf2 = 0;
        }
        c15uv.d = iValueOf2;
        c15uv.h = commentSwitchType;
        List<C359090Dvk> tagsInfo = commentNodeVO.getTagsInfo();
        if (tagsInfo != null) {
            Iterator<T> it = tagsInfo.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C359090Dvk) next).LIZ, "2")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C359090Dvk c359090Dvk = (C359090Dvk) next;
            if (c359090Dvk != null) {
                c15uv.i = String.valueOf(c359090Dvk.LIZIZ);
            }
        }
        c15uv.j = Integer.valueOf(i2);
        C0DMV.LIZIZ(c15uv, context, null);
    }

    public static void LJIIL(int i, int i2, int i3, int i4, CommentNodeVO commentNodeVO, Context context, int i5, String commentSwitchType) {
        String str;
        Long lValueOf;
        List<C359090Dvk> tagsInfo;
        Intrinsics.checkNotNullParameter(commentSwitchType, "commentSwitchType");
        C15UT c15ut = new C15UT();
        if (i == 1) {
            str = UGCMonitor.TYPE_VIDEO;
        } else {
            str = "picture";
        }
        c15ut.a = str;
        Object obj = null;
        if (commentNodeVO != null) {
            lValueOf = Long.valueOf(commentNodeVO.getId());
        } else {
            lValueOf = null;
        }
        c15ut.b = String.valueOf(lValueOf);
        c15ut.c = Integer.valueOf(i2);
        c15ut.e = Integer.valueOf(i3);
        c15ut.d = Integer.valueOf(i4);
        c15ut.h = Integer.valueOf(i5);
        c15ut.g = commentSwitchType;
        C0DMN.LIZ.getClass();
        String str2 = C0DMN.LIZIZ;
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c15ut.i = str2;
        c15ut.j = GeckoXAdapter.INVALID_BUCKET_ID;
        if (commentNodeVO != null && (tagsInfo = commentNodeVO.getTagsInfo()) != null) {
            Iterator<T> it = tagsInfo.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C359090Dvk) next).LIZ, "2")) {
                    obj = next;
                    break;
                }
            }
            C359090Dvk c359090Dvk = (C359090Dvk) obj;
            if (c359090Dvk != null) {
                String strValueOf = String.valueOf(c359090Dvk.LIZIZ);
                Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                c15ut.f = strValueOf;
            }
        }
        C0DMV.LIZIZ(c15ut, context, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"comment_module", "with_same_comment"}));
    }

    public static void LJIJJ(final StatTagItem statTagItem, final Context context, final int i, String pageName, final boolean z, final String tagType, final String skuName, final Map map) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        Intrinsics.checkNotNullParameter(skuName, "skuName");
        if (statTagItem == null) {
            return;
        }
        String tagName = statTagItem.getTagName();
        Intrinsics.checkNotNullParameter(tagName, "<set-?>");
        C15UQ.u = tagName;
        C335740CzB.LIZ.getClass();
        if (!C335740CzB.LIZ()) {
            C15UX c15ux = new C15UX();
            String strValueOf = String.valueOf(i);
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            c15ux.d = strValueOf;
            String tagName2 = statTagItem.getTagName();
            Intrinsics.checkNotNullParameter(tagName2, "<set-?>");
            c15ux.b = tagName2;
            String strLIZ = C345000DXr.LIZ(statTagItem.getCount());
            Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
            c15ux.e = strLIZ;
            if (!statTagItem.isStat()) {
                C15UM c15um = LIZ;
                long sentiment = statTagItem.getSentiment();
                c15um.getClass();
                String strLIZ2 = LIZ(sentiment);
                Intrinsics.checkNotNullParameter(strLIZ2, "<set-?>");
                c15ux.f = strLIZ2;
            }
            c15ux.i = tagType;
            c15ux.h = z;
            String strValueOf2 = String.valueOf(statTagItem.getId());
            Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
            c15ux.c = strValueOf2;
            c15ux.j = skuName;
            if (map != null && !map.isEmpty()) {
                c15ux.appendParam(map);
            }
            C0DMV.LIZIZ(c15ux, context, CollectionsKt__CollectionsJVMKt.listOf("tag_type"));
            return;
        }
        Single.fromCallable(new Callable() { // from class: X.15UP
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C15UX c15ux2 = new C15UX();
                String strValueOf3 = String.valueOf(i);
                Intrinsics.checkNotNullParameter(strValueOf3, "<set-?>");
                c15ux2.d = strValueOf3;
                String tagName3 = statTagItem.getTagName();
                Intrinsics.checkNotNullParameter(tagName3, "<set-?>");
                c15ux2.b = tagName3;
                String strLIZ3 = C345000DXr.LIZ(statTagItem.getCount());
                Intrinsics.checkNotNullParameter(strLIZ3, "<set-?>");
                c15ux2.e = strLIZ3;
                if (!statTagItem.isStat()) {
                    C15UM c15um2 = C15UM.LIZ;
                    long sentiment2 = statTagItem.getSentiment();
                    c15um2.getClass();
                    String strLIZ4 = C15UM.LIZ(sentiment2);
                    Intrinsics.checkNotNullParameter(strLIZ4, "<set-?>");
                    c15ux2.f = strLIZ4;
                }
                String str = tagType;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c15ux2.i = str;
                c15ux2.h = z;
                String strValueOf4 = String.valueOf(statTagItem.getId());
                Intrinsics.checkNotNullParameter(strValueOf4, "<set-?>");
                c15ux2.c = strValueOf4;
                String str2 = skuName;
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c15ux2.j = str2;
                Map map2 = map;
                if (map2 != null && !map2.isEmpty()) {
                    c15ux2.appendParam(map);
                }
                C0DMV.LIZ(c15ux2, context);
                c15ux2.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c15ux2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c15ux2;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(65), 108), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(66), 108));
    }

    public static void LJIILLIIL(final int i, final int i2, final int i3, final int i4, final String commentSwitchType, final String str, final String str2, final Context context, final int i5) {
        String str3;
        Intrinsics.checkNotNullParameter(commentSwitchType, "commentSwitchType");
        C344460DVp.LIZ.getClass();
        if (!C344460DVp.LIZJ) {
            C15US c15us = new C15US();
            if (i == 1) {
                str3 = UGCMonitor.TYPE_VIDEO;
            } else {
                str3 = "picture";
            }
            c15us.a = str3;
            if (str != null) {
                c15us.b = str;
            }
            c15us.c = Integer.valueOf(i2);
            c15us.e = Integer.valueOf(i3);
            c15us.d = Integer.valueOf(i4);
            c15us.g = commentSwitchType;
            c15us.h = Integer.valueOf(i5);
            C0DMN.LIZ.getClass();
            c15us.k = GeckoXAdapter.INVALID_BUCKET_ID;
            if (str2 != null) {
                c15us.f = str2;
            }
            C0DMV.LIZIZ(c15us, context, CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"comment_module", "with_same_comment"}));
            return;
        }
        Single.fromCallable(new Callable() { // from class: X.15UR
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str4;
                C15US c15us2 = new C15US();
                if (i == 1) {
                    str4 = UGCMonitor.TYPE_VIDEO;
                } else {
                    str4 = "picture";
                }
                c15us2.a = str4;
                String str5 = str;
                String str6 = "";
                if (str5 == null) {
                    str5 = "";
                }
                c15us2.b = str5;
                c15us2.c = Integer.valueOf(i2);
                c15us2.e = Integer.valueOf(i3);
                c15us2.d = Integer.valueOf(i4);
                String str7 = commentSwitchType;
                Intrinsics.checkNotNullParameter(str7, "<set-?>");
                c15us2.g = str7;
                c15us2.h = Integer.valueOf(i5);
                String str8 = str2;
                if (str8 != null) {
                    str6 = str8;
                }
                c15us2.f = str6;
                C0DMN.LIZ.getClass();
                String str9 = C0DMN.LIZIZ;
                Intrinsics.checkNotNullParameter(str9, "<set-?>");
                c15us2.j = str9;
                c15us2.k = GeckoXAdapter.INVALID_BUCKET_ID;
                C0DMV.LIZ(c15us2, context);
                c15us2.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c15us2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c15us2;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(65), 108), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(66), 108));
    }

    public static void LJIL(final Context context, final StatTagItem tagItem, final int i, final boolean z, final String pageName, final boolean z2, final String tagType, final String skuName, final Map map) {
        Intrinsics.checkNotNullParameter(tagItem, "tagItem");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(tagType, "tagType");
        Intrinsics.checkNotNullParameter(skuName, "skuName");
        C344460DVp.LIZ.getClass();
        if (!C344460DVp.LIZJ) {
            C15UW c15uw = new C15UW();
            String strValueOf = String.valueOf(i);
            Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
            c15uw.c = strValueOf;
            String tagName = tagItem.getTagName();
            Intrinsics.checkNotNullParameter(tagName, "<set-?>");
            c15uw.b = tagName;
            c15uw.j = skuName;
            String strLIZ = C345000DXr.LIZ(tagItem.getCount());
            Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
            c15uw.d = strLIZ;
            if (z2) {
                c15uw.e = ProfileManager.VERSION;
            } else {
                c15uw.e = "0";
            }
            if (!tagItem.isStat()) {
                C15UM c15um = LIZ;
                long sentiment = tagItem.getSentiment();
                c15um.getClass();
                String strLIZ2 = LIZ(sentiment);
                Intrinsics.checkNotNullParameter(strLIZ2, "<set-?>");
                c15uw.f = strLIZ2;
            }
            c15uw.i = tagType;
            String strValueOf2 = String.valueOf(tagItem.getId());
            Intrinsics.checkNotNullParameter(strValueOf2, "<set-?>");
            c15uw.k = strValueOf2;
            c15uw.h = z;
            c15uw.a = pageName;
            if (map != null && !map.isEmpty()) {
                c15uw.appendParam(map);
            }
            C0DMV.LIZIZ(c15uw, context, CollectionsKt__CollectionsJVMKt.listOf("tag_type"));
            return;
        }
        Single.fromCallable(new Callable() { // from class: X.15UN
            @Override // java.util.concurrent.Callable
            public final Object call() {
                C15UW c15uw2 = new C15UW();
                String strValueOf3 = String.valueOf(i);
                Intrinsics.checkNotNullParameter(strValueOf3, "<set-?>");
                c15uw2.c = strValueOf3;
                String strValueOf4 = String.valueOf(tagItem.getId());
                Intrinsics.checkNotNullParameter(strValueOf4, "<set-?>");
                c15uw2.k = strValueOf4;
                String str = skuName;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                c15uw2.j = str;
                String tagName2 = tagItem.getTagName();
                Intrinsics.checkNotNullParameter(tagName2, "<set-?>");
                c15uw2.b = tagName2;
                String strLIZ3 = C345000DXr.LIZ(tagItem.getCount());
                Intrinsics.checkNotNullParameter(strLIZ3, "<set-?>");
                c15uw2.d = strLIZ3;
                if (z2) {
                    c15uw2.e = ProfileManager.VERSION;
                } else {
                    c15uw2.e = "0";
                }
                if (!tagItem.isStat()) {
                    C15UM c15um2 = C15UM.LIZ;
                    long sentiment2 = tagItem.getSentiment();
                    c15um2.getClass();
                    String strLIZ4 = C15UM.LIZ(sentiment2);
                    Intrinsics.checkNotNullParameter(strLIZ4, "<set-?>");
                    c15uw2.f = strLIZ4;
                }
                String str2 = tagType;
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                c15uw2.i = str2;
                c15uw2.h = z;
                String str3 = pageName;
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                c15uw2.a = str3;
                Map map2 = map;
                if (map2 != null && !map2.isEmpty()) {
                    c15uw2.appendParam(map);
                }
                C0DMV.LIZ(c15uw2, context);
                c15uw2.buildLogParams();
                InterfaceC330220CqH.LIZ.getClass();
                c15uw2.appendParam("async_ab", ProfileManager.VERSION, C330200CqF.LIZIZ);
                return c15uw2;
            }
        }).subscribeOn(Schedulers.computation()).observeOn(Schedulers.io()).subscribe(new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(65), 108), new AConsumerS95S0100000_7((Function1) AFLambdaS359S0000000_7.get$arr$(66), 108));
    }
}
