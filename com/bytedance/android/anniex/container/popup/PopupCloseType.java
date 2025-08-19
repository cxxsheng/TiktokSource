package com.bytedance.android.anniex.container.popup;

import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes39.dex */
public enum PopupCloseType {
    SYSTEM_BACK { // from class: com.bytedance.android.anniex.container.popup.PopupCloseType.SYSTEM_BACK
        @Override // com.bytedance.android.anniex.container.popup.PopupCloseType
        public String getTag(boolean z) {
            if (z) {
                return CloseType.SystemBack.getTag();
            }
            return getTag();
        }
    },
    PULL_DOWN { // from class: com.bytedance.android.anniex.container.popup.PopupCloseType.PULL_DOWN
        @Override // com.bytedance.android.anniex.container.popup.PopupCloseType
        public String getTag(boolean z) {
            if (z) {
                return CloseType.PullDown.getTag();
            }
            return getTag();
        }
    },
    CLICK_MASK { // from class: com.bytedance.android.anniex.container.popup.PopupCloseType.CLICK_MASK
        @Override // com.bytedance.android.anniex.container.popup.PopupCloseType
        public String getTag(boolean z) {
            if (z) {
                return CloseType.MaskClick.getTag();
            }
            return getTag();
        }
    },
    UNKNOWN { // from class: com.bytedance.android.anniex.container.popup.PopupCloseType.UNKNOWN
        @Override // com.bytedance.android.anniex.container.popup.PopupCloseType
        public String getTag(boolean z) {
            if (z) {
                return CloseType.UnKnown.getTag();
            }
            return getTag();
        }
    };

    public final String tag;

    PopupCloseType() {
        throw null;
    }

    public abstract String getTag(boolean z);

    public final String getTag() {
        return this.tag;
    }

    PopupCloseType(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this.tag = str;
    }

    public static /* synthetic */ String getTag$default(PopupCloseType popupCloseType, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = IConditionCallKt.enableAnnieXLiveDialogClickMaskCloseFix();
            }
            return popupCloseType.getTag(z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTag");
    }
}
