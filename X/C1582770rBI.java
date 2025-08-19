package X;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.bytedance.android.live.base.model.data.activityemoji.ActivityEmojiGroup;
import com.bytedance.android.live.base.model.data.activityemoji.EffectiveActivityEmojiGroup;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.api.IInteractivityInjectService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rBI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1582770rBI extends AbstractC1581920r9v {
    public ImageButton c;
    public ImageButton d;
    public ImageView e;
    public FrameLayout f;
    public FrameLayout g;
    public LinearLayout h;
    public LinearLayout i;
    public ImageButton j;
    public ImageButton k;
    public ImageButton l;

    /* renamed from: m, reason: collision with root package name */
    public String f3457m;
    public boolean n;
    public final /* synthetic */ C1582760rBH o;

    public final PluginProperty<Integer> LJIIIZ() {
        return new PluginProperty<>(this.f3457m, 0);
    }

    public final String LJIIIIZZ() {
        EffectiveActivityEmojiGroup effectiveActivityEmojiGroupLIZJ;
        ActivityEmojiGroup emojiGroup;
        AbstractC1582200rAN abstractC1582200rAN = this.o.LIZ;
        boolean z = false;
        if (abstractC1582200rAN != null && abstractC1582200rAN.LJJJJLI()) {
            z = true;
        }
        if (!z || (effectiveActivityEmojiGroupLIZJ = C1578090r3k.LIZJ()) == null || (emojiGroup = effectiveActivityEmojiGroupLIZJ.getEmojiGroup()) == null) {
            return null;
        }
        return emojiGroup.getIdStr();
    }

    public static void LJIIJ(String str) {
        HashMap map = new HashMap();
        map.put("click_icon", str);
        map.put("screen_type", "landscape");
        IInteractivityInjectService iInteractivityInjectService = (IInteractivityInjectService) ServiceManager.getService(IInteractivityInjectService.class);
        if (iInteractivityInjectService != null) {
            iInteractivityInjectService.buildVsRoomLog(null, map);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_comment_expansion_module_click", map, IRoom.class, C274780Aj3.class);
    }

    public final void LJII(boolean z) {
        if (z) {
            LinearLayout linearLayout = this.i;
            if (linearLayout != null) {
                UtilityKotlinExtentionsKt.LJIL(linearLayout);
            }
            LinearLayout linearLayout2 = this.h;
            if (linearLayout2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(linearLayout2);
            }
        } else {
            LinearLayout linearLayout3 = this.i;
            if (linearLayout3 != null) {
                UtilityKotlinExtentionsKt.LJIJI(linearLayout3);
            }
            LinearLayout linearLayout4 = this.h;
            if (linearLayout4 != null) {
                UtilityKotlinExtentionsKt.LJIL(linearLayout4);
            }
        }
        InterfaceC1575530qzc interfaceC1575530qzcLJJJJI = this.b.LJJJJI();
        if (interfaceC1575530qzcLJJJJI != null && interfaceC1575530qzcLJJJJI.mW0() && !C1576120r0Z.LIZ(this.b.LJJIL())) {
            LinearLayout linearLayout5 = this.i;
            if (linearLayout5 != null) {
                UtilityKotlinExtentionsKt.LJIJI(linearLayout5);
            }
            LinearLayout linearLayout6 = this.h;
            if (linearLayout6 != null) {
                UtilityKotlinExtentionsKt.LJIJI(linearLayout6);
            }
        }
    }

    public final void LJIIJJI(boolean z) {
        if (z) {
            ImageButton imageButton = this.l;
            if (imageButton != null) {
                imageButton.setImageResource(R.drawable.__res_0x7f086d5a);
            }
            ImageButton imageButton2 = this.k;
            if (imageButton2 != null) {
                imageButton2.setImageResource(R.drawable.__res_0x7f086d50);
            }
            ImageButton imageButton3 = this.l;
            if (imageButton3 != null) {
                imageButton3.setClickable(true);
            }
            ImageButton imageButton4 = this.k;
            if (imageButton4 != null) {
                imageButton4.setClickable(true);
            }
            ImageButton imageButton5 = this.l;
            if (imageButton5 != null) {
                imageButton5.setEnabled(true);
            }
            ImageButton imageButton6 = this.k;
            if (imageButton6 != null) {
                imageButton6.setEnabled(true);
                return;
            }
            return;
        }
        ImageButton imageButton7 = this.l;
        if (imageButton7 != null) {
            imageButton7.setImageResource(R.drawable.__res_0x7f086d59);
        }
        ImageButton imageButton8 = this.k;
        if (imageButton8 != null) {
            imageButton8.setImageResource(R.drawable.__res_0x7f086d4f);
        }
        ImageButton imageButton9 = this.k;
        if (imageButton9 != null) {
            imageButton9.setClickable(false);
        }
        ImageButton imageButton10 = this.l;
        if (imageButton10 != null) {
            imageButton10.setClickable(false);
        }
        ImageButton imageButton11 = this.l;
        if (imageButton11 != null) {
            imageButton11.setEnabled(false);
        }
        ImageButton imageButton12 = this.k;
        if (imageButton12 == null) {
            return;
        }
        imageButton12.setEnabled(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1582770rBI(C1582760rBH c1582760rBH, View view, AbstractC1582200rAN panelBridge) {
        super(view, panelBridge);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(panelBridge, "panelBridge");
        this.o = c1582760rBH;
        this.f3457m = "portrait_control_emoji_";
    }
}
