package X;

import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.message.model.IMemberMessage;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0rRy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1593110rRy {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(BaseEnterUserMessage baseEnterUserMessage) {
        IImageModel textIcon;
        IMemberMessage.IEffectConfigBean iEffectConfigBean;
        IMemberMessage.IEffectConfigBean iEffectConfigBean2 = baseEnterUserMessage.LJIIJ;
        if (iEffectConfigBean2 == null || (textIcon = iEffectConfigBean2.getTextIcon()) == null || (iEffectConfigBean = baseEnterUserMessage.LJIIJ) == null || iEffectConfigBean.getType() != 3 || !TextUtils.isEmpty(C0L55.LIZ(textIcon))) {
            return false;
        }
        return true;
    }
}
