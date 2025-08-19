package X;

import com.bytedance.android.ec.core.utils.JsonUtil;
import com.bytedance.android.ec.model.response.action.ECBizActionData;
import com.bytedance.android.ec.model.response.action.ECBizParamsAddCart;
import com.bytedance.android.ec.model.response.action.ECBizParamsChangeStore;
import com.bytedance.android.ec.model.response.action.ECCheckAction;
import com.bytedance.android.ec.model.response.action.ECDialogAction;
import com.bytedance.android.ec.model.response.action.ECDialogData;
import com.bytedance.android.ec.model.response.action.ECJumpAction;
import com.bytedance.android.ec.model.response.action.ECJumpData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OSF, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OSF {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final C0OSP<?> LIZ(ECCheckAction eCCheckAction) {
        String strLIZ;
        String strLIZ2;
        String strLIZ3;
        String strLIZ4;
        ECJumpAction jumpAction;
        Intrinsics.checkNotNullParameter(eCCheckAction, "<this>");
        int actionType = eCCheckAction.getActionType();
        Object objFromJson = null;
        if (actionType != 1) {
            if (actionType != 3) {
                if (actionType != 4 || (jumpAction = eCCheckAction.getJumpAction()) == null) {
                    return null;
                }
                return new C0OSP<>("LiveList", LIZJ(eCCheckAction.getActionType(), null), new ECJumpData(jumpAction.getAppendParamsType(), jumpAction.getJumpUrl(), Boolean.FALSE));
            }
            ECDialogData dialog = eCCheckAction.getDialog();
            if (dialog == null) {
                return null;
            }
            return new C0OSP<>("LiveList", LIZJ(eCCheckAction.getActionType(), null), dialog);
        }
        ECBizActionData bizAction = eCCheckAction.getBizAction();
        if (bizAction == null) {
            return null;
        }
        String strLIZJ = LIZJ(eCCheckAction.getActionType(), bizAction.getActionName());
        String str = "";
        switch (strLIZJ.hashCode()) {
            case -1236338690:
                if (strLIZJ.equals("add_cart")) {
                    JsonUtil jsonUtil = JsonUtil.INSTANCE;
                    ECBizActionData bizAction2 = eCCheckAction.getBizAction();
                    if (bizAction2 != null && (strLIZ4 = bizAction2.LIZ()) != null) {
                        str = strLIZ4;
                    }
                    objFromJson = jsonUtil.fromJson(str, ECBizParamsAddCart.class);
                    break;
                }
                break;
            case -826929628:
                if (strLIZJ.equals("open_page_list_show_dialog")) {
                    JsonUtil jsonUtil2 = JsonUtil.INSTANCE;
                    ECBizActionData bizAction3 = eCCheckAction.getBizAction();
                    if (bizAction3 != null && (strLIZ3 = bizAction3.LIZ()) != null) {
                        str = strLIZ3;
                    }
                    objFromJson = jsonUtil2.fromJson(str, C623830OSc.class);
                    break;
                }
                break;
            case 804212474:
                if (strLIZJ.equals("add_cart_open_page_list")) {
                    JsonUtil jsonUtil3 = JsonUtil.INSTANCE;
                    ECBizActionData bizAction4 = eCCheckAction.getBizAction();
                    if (bizAction4 != null && (strLIZ2 = bizAction4.LIZ()) != null) {
                        str = strLIZ2;
                    }
                    objFromJson = jsonUtil3.fromJson(str, C0OSH.class);
                    break;
                }
                break;
            case 1045365711:
                if (strLIZJ.equals("add_cart_jump")) {
                    JsonUtil jsonUtil4 = JsonUtil.INSTANCE;
                    ECBizActionData bizAction5 = eCCheckAction.getBizAction();
                    if (bizAction5 != null && (strLIZ = bizAction5.LIZ()) != null) {
                        str = strLIZ;
                    }
                    objFromJson = jsonUtil4.fromJson(str, C0OSG.class);
                    break;
                }
                break;
        }
        return new C0OSP<>("LiveList", strLIZJ, objFromJson);
    }

    public static final Object LIZIZ(String str, ECDialogAction eCDialogAction) {
        int appendParamsType;
        String strLIZ;
        String jumpUrl = null;
        if (eCDialogAction == null) {
            return null;
        }
        if (Intrinsics.areEqual(str, "biz_change_store")) {
            JsonUtil jsonUtil = JsonUtil.INSTANCE;
            ECBizActionData bizAction = eCDialogAction.getBizAction();
            if (bizAction == null || (strLIZ = bizAction.LIZ()) == null) {
                strLIZ = "";
            }
            return jsonUtil.fromJson(strLIZ, ECBizParamsChangeStore.class);
        }
        if (!Intrinsics.areEqual(str, "open_schema")) {
            return null;
        }
        ECJumpAction jumpAction = eCDialogAction.getJumpAction();
        if (jumpAction != null) {
            appendParamsType = jumpAction.getAppendParamsType();
        } else {
            appendParamsType = 0;
        }
        ECJumpAction jumpAction2 = eCDialogAction.getJumpAction();
        if (jumpAction2 != null) {
            jumpUrl = jumpAction2.getJumpUrl();
        }
        return new ECJumpData(appendParamsType, jumpUrl, Boolean.FALSE);
    }

    public static final String LIZJ(int i, String str) {
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    return "none";
                }
                return "open_schema";
            }
            return "show_dialog";
        }
        if (str == null) {
            return "none";
        }
        switch (str.hashCode()) {
            case -2097270865:
                if (!str.equals("ADD_CART_JUMP")) {
                    return "none";
                }
                return "add_cart_jump";
            case -811145358:
                if (!str.equals("CHANGE_STORE")) {
                    return "none";
                }
                return "biz_change_store";
            case -424159202:
                if (!str.equals("ADD_CART")) {
                    return "none";
                }
                return "add_cart";
            case -2350374:
                if (!str.equals("ADD_CART_OPEN_PAGE_LIST")) {
                    return "none";
                }
                return "add_cart_open_page_list";
            case 462619172:
                if (!str.equals("OPEN_PAGE_LIST_SHOW_DIALOG")) {
                    return "none";
                }
                return "open_page_list_show_dialog";
            default:
                return "none";
        }
    }
}
