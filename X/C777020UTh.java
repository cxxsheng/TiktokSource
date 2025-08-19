package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("familiar_recommend_entrance_action_block_list")
/* renamed from: X.0UTh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C777020UTh {
    public static final C777020UTh LIZ = new C777020UTh();

    @Group(isDefault = true, value = "默认值")
    public static final C777010UTg LIZIZ = new C777010UTg(null, null, null);

    public static C777010UTg LIZ() {
        ABManager aBManager = ABManager.getInstance();
        C777010UTg c777010UTg = LIZIZ;
        C777010UTg c777010UTg2 = (C777010UTg) aBManager.getValueSafely(true, "familiar_recommend_entrance_action_block_list", 31744, C777010UTg.class, c777010UTg);
        if (c777010UTg2 != null) {
            return c777010UTg2;
        }
        return c777010UTg;
    }
}
