package X;

import android.graphics.Point;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Pxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666200Pxv {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJIIIZ(InterfaceC668390Q3m interfaceC668390Q3m) {
        C1486630ogE c1486630ogE;
        if (C637530Osm.LIZ.getValue().intValue() >= 2 && (interfaceC668390Q3m instanceof C1486630ogE) && (c1486630ogE = (C1486630ogE) interfaceC668390Q3m) != null) {
            c1486630ogE.g.release();
        }
    }

    public static JsonObject LJII(C666190Pxu info) {
        Intrinsics.checkNotNullParameter(info, "info");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("x", Integer.valueOf(info.LIZ));
        jsonObject.addProperty("y", Integer.valueOf(info.LIZIZ));
        jsonObject.addProperty("width", Integer.valueOf(info.LIZJ));
        jsonObject.addProperty("height", Integer.valueOf(info.LIZLLL));
        return jsonObject;
    }

    public static Point LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        float x = view.getX();
        float y = view.getY();
        Object parent = view.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        while (true) {
            View view2 = (View) parent;
            if (view2.getId() != R.id.owl) {
                x += view2.getX();
                y += view2.getY();
                parent = view2.getParent();
                Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            } else {
                return new Point(MathKt__MathJVMKt.roundToInt(x), MathKt__MathJVMKt.roundToInt(y));
            }
        }
    }

    public static C666390PyE LIZJ(LinkMicRecyclerView linkMicRecyclerView) {
        View view;
        int x;
        int y;
        int left;
        View view2;
        View view3;
        View view4;
        View view5;
        View view6;
        C666390PyE c666390PyE = new C666390PyE();
        if (C668970Q5s.LJJJJ().LJFF()) {
            Object parent = linkMicRecyclerView.getParent();
            if (parent instanceof ViewGroup) {
                view = (View) parent;
            } else {
                view = null;
            }
            int top = 0;
            if (view != null) {
                x = (int) view.getX();
            } else {
                x = 0;
            }
            c666390PyE.LIZ = x;
            Object parent2 = linkMicRecyclerView.getParent();
            if ((parent2 instanceof ViewGroup) && (view6 = (View) parent2) != null) {
                y = (int) view6.getY();
            } else {
                y = 0;
            }
            c666390PyE.LIZIZ = y;
            Object parent3 = linkMicRecyclerView.getParent();
            if ((parent3 instanceof ViewGroup) && (view5 = (View) parent3) != null) {
                left = view5.getLeft();
            } else {
                left = 0;
            }
            c666390PyE.LIZLLL = left;
            Object parent4 = linkMicRecyclerView.getParent();
            if ((parent4 instanceof ViewGroup) && (view4 = (View) parent4) != null) {
                top = view4.getTop();
            }
            c666390PyE.LIZJ = top;
            Object parent5 = linkMicRecyclerView.getParent();
            if ((parent5 instanceof ViewGroup) && (view3 = (View) parent5) != null) {
                view3.getRight();
            }
            Object parent6 = linkMicRecyclerView.getParent();
            if ((parent6 instanceof ViewGroup) && (view2 = (View) parent6) != null) {
                view2.getBottom();
            }
            return c666390PyE;
        }
        c666390PyE.LIZ = (int) linkMicRecyclerView.getX();
        c666390PyE.LIZIZ = (int) linkMicRecyclerView.getY();
        c666390PyE.LIZLLL = linkMicRecyclerView.getLeft();
        c666390PyE.LIZJ = linkMicRecyclerView.getTop();
        linkMicRecyclerView.getRight();
        linkMicRecyclerView.getBottom();
        return c666390PyE;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C666080Pxj LIZLLL(com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView r20) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C666200Pxv.LIZLLL(com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView):X.0Pxj");
    }

    public static JsonObject LJIIIIZZ(List subtitleItems) {
        List<String> listEmptyList;
        List<String> listEmptyList2;
        List<String> listEmptyList3;
        Intrinsics.checkNotNullParameter(subtitleItems, "subtitleItems");
        JsonObject jsonObject = new JsonObject();
        JsonArray jsonArray = new JsonArray();
        ArrayList arrayList = (ArrayList) subtitleItems;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            JsonObject jsonObject2 = new JsonObject();
            C666310Py6 c666310Py6 = (C666310Py6) arrayList.get(i);
            jsonObject2.addProperty("rtc_user_id", c666310Py6.LIZIZ);
            jsonObject2.addProperty("text", c666310Py6.LIZJ);
            jsonObject2.addProperty("sequence", Integer.valueOf(c666310Py6.LIZLLL));
            jsonObject2.addProperty("definite", Boolean.valueOf(c666310Py6.LJ));
            IBaseUser iBaseUser = c666310Py6.LIZ;
            if (iBaseUser != null) {
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.addProperty("id_str", iBaseUser.getIdString());
                jsonObject3.addProperty("short_id", Long.valueOf(iBaseUser.getShortId()));
                jsonObject3.addProperty("sec_uid", iBaseUser.getSecUid());
                jsonObject3.addProperty("nickname", iBaseUser.getRealNickName());
                jsonObject3.addProperty("is_anonymous", Boolean.valueOf(iBaseUser.isAnonymous()));
                jsonObject3.addProperty("signature", iBaseUser.getSignature());
                if (!C644980PBl.LIZ.getValue().LIZ()) {
                    IImageModel avatarThumb = iBaseUser.getAvatarThumb();
                    if (avatarThumb == null || (listEmptyList = avatarThumb.getUrls()) == null) {
                        listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (!listEmptyList.isEmpty()) {
                        jsonObject3.addProperty("avatar", listEmptyList.get(0));
                    }
                    IImageModel avatarMedium = iBaseUser.getAvatarMedium();
                    if (avatarMedium == null || (listEmptyList2 = avatarMedium.getUrls()) == null) {
                        listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (listEmptyList2.size() > 0) {
                        jsonObject3.addProperty("avatar_medium", listEmptyList2.get(0));
                    }
                    IImageModel avatarLarge = iBaseUser.getAvatarLarge();
                    if (avatarLarge == null || (listEmptyList3 = avatarLarge.getUrls()) == null) {
                        listEmptyList3 = CollectionsKt__CollectionsKt.emptyList();
                    }
                    if (listEmptyList3.size() > 0) {
                        jsonObject3.addProperty("avatar_large", listEmptyList3.get(0));
                    }
                }
                jsonObject2.add("user", jsonObject3);
            }
            jsonArray.add(jsonObject2);
        }
        jsonObject.add("subtitle_list", jsonArray);
        return jsonObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0174  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.google.gson.JsonObject LJI(X.C666080Pxj r12) {
        /*
            Method dump skipped, instructions count: 719
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C666200Pxv.LJI(X.0Pxj):com.google.gson.JsonObject");
    }

    public static boolean LJFF(IUserAttr iUserAttr, IUserAttr iUserAttr2) {
        Boolean boolValueOf;
        Boolean boolValueOf2;
        List<Integer> adminPrivileges;
        List<Integer> adminPrivileges2 = null;
        if (iUserAttr != null) {
            boolValueOf = Boolean.valueOf(iUserAttr.isAdmin());
        } else {
            boolValueOf = null;
        }
        if (iUserAttr2 != null) {
            boolValueOf2 = Boolean.valueOf(iUserAttr2.isAdmin());
        } else {
            boolValueOf2 = null;
        }
        if (!Intrinsics.areEqual(boolValueOf, boolValueOf2)) {
            return true;
        }
        if (iUserAttr != null) {
            adminPrivileges = iUserAttr.getAdminPrivileges();
        } else {
            adminPrivileges = null;
        }
        if (iUserAttr2 != null) {
            adminPrivileges2 = iUserAttr2.getAdminPrivileges();
        }
        if (adminPrivileges == null) {
            if (adminPrivileges2 != null) {
                return true;
            }
        } else {
            if (adminPrivileges2 == null || adminPrivileges.size() != adminPrivileges2.size()) {
                return true;
            }
            List listSorted = CollectionsKt___CollectionsKt.sorted(adminPrivileges);
            List listSorted2 = CollectionsKt___CollectionsKt.sorted(adminPrivileges2);
            int size = listSorted.size();
            for (int i = 0; i < size; i++) {
                if (((Number) listSorted.get(i)).intValue() != ((Number) listSorted2.get(i)).intValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C666080Pxj LJ(com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView r17, int r18) {
        /*
            Method dump skipped, instructions count: 260
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C666200Pxv.LJ(com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkMicRecyclerView, int):X.0Pxj");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C666080Pxj LIZ(LinkWindowLayoutConfig layoutConfig, int i, int i2) {
        C666190Pxu c666190Pxu;
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        C667060PzJ c667060PzJ = layoutConfig.LJIILL;
        int size = 0;
        if (c667060PzJ != null) {
            C0CFS c0cfs = c667060PzJ.LIZJ;
            int i3 = c0cfs.LIZ;
            int i4 = c0cfs.LIZIZ;
            int i5 = c0cfs.LIZJ;
            int i6 = c0cfs.LIZLLL;
            if (i3 < 0) {
                i5 += i3;
                i3 = 0;
            }
            if (i4 < 0) {
                i6 += i4;
                i4 = 0;
            }
            c666190Pxu = new C666190Pxu(i3, i4, i5, i6);
        } else {
            c666190Pxu = new C666190Pxu(0, layoutConfig.LJIIZILJ(i2), i, (int) layoutConfig.LJIJ(i, i2));
        }
        List<C666830Pyw> listLJIIIIZZ = layoutConfig.LJIIIIZZ();
        if (listLJIIIIZZ != null) {
            size = listLJIIIIZZ.size();
        }
        ArrayList arrayList = new ArrayList(size);
        return new C666080Pxj((Integer) null, c666190Pxu, (C666190Pxu) (0 == true ? 1 : 0), (List) arrayList, 3);
    }
}
