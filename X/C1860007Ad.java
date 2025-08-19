package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.view.View;
import android.view.Window;
import android.view.animation.Interpolator;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.message.model.TempStateAreaReachMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07Ad, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1860007Ad {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJ(final View iconView) {
        Intrinsics.checkNotNullParameter(iconView, "iconView");
        if (iconView instanceof HSImageView) {
            HSImageView hSImageView = (HSImageView) iconView;
            ObjectAnimator objectAnimatorLJFF = LJFF(hSImageView, false);
            ObjectAnimator objectAnimatorLJFF2 = LJFF(hSImageView, true);
            TimonTransmit.android_animation_Animator_addListener(objectAnimatorLJFF, new AnimatorListenerAdapter() { // from class: X.07Ae
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    ImageUtil.LJ((ImageView) iconView, C07B0.LIZJ.LIZ(), 0);
                }
            });
            final AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.play(objectAnimatorLJFF).before(objectAnimatorLJFF2);
            TimonTransmit.android_view_View_postDelayed(iconView, new Runnable() { // from class: X.07Af
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    animatorSet.start();
                }
            }, 750L);
        }
    }

    public static void LIZ(DataCenter dataCenter, Window window) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        if (window != null && !DataCenterExtensionsKt.isAnchor(dataCenter, false) && C1503405np.LIZIZ && C1503405np.LIZJ) {
            C071K.LIZJ.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
            if (C1503405np.LIZJ()) {
                window.setStatusBarColor(0);
            } else {
                window.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
            }
        }
    }

    public static void LIZJ(DataCenter dc, boolean z) {
        Object obj;
        String str;
        Intrinsics.checkNotNullParameter(dc, "dc");
        if (!DataCenterExtensionsKt.isAnchor(dc, false)) {
            HashMap map = new HashMap();
            Object obj2 = dc.get("data_more_dialog_is_show_interact_more", (String) Boolean.FALSE);
            Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            String str2 = ProfileManager.VERSION;
            if (!zBooleanValue) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            map.put("is_connection_button", obj);
            if (!C07NN.LIZLLL(dc).ch()) {
                str2 = "0";
            }
            map.put("is_paidlive", str2);
            map.put("watch_paidlive_status", C07NN.LIZLLL(dc).LIZJ().LJIIJ(dc));
            if (z) {
                str = "portrait";
            } else {
                str = "landscape";
            }
            map.put("vs_screen_type", str);
            C2359291HGy.LIZLLL().sendLog("livesdk_more_page_show", map, C274780Aj3.class, Room.class);
        }
    }

    public static void LIZLLL(DataCenter dc, boolean z) {
        String idStr;
        String str;
        Intrinsics.checkNotNullParameter(dc, "dc");
        Room room = DataCenterExtensionsKt.room(dc);
        HashMap map = new HashMap();
        User owner = room.getOwner();
        if (owner == null || (idStr = owner.getIdStr()) == null) {
            idStr = "0";
        }
        map.put("anchor_id", idStr);
        map.put("room_id", String.valueOf(room.getId()));
        if (z) {
            str = "animation";
        } else {
            str = LiveAudienceAvatarConfig.DEFAULT;
        }
        map.put("icon_type", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_anchor_gift_icon_show", map, new Object[0]);
    }

    public static ObjectAnimator LJFF(HSImageView hSImageView, boolean z) {
        PropertyValuesHolder propertyValuesHolderOfFloat;
        PropertyValuesHolder propertyValuesHolderOfFloat2;
        Interpolator interpolatorCreate;
        if (!z) {
            propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.8f, 0.6f, 0.4f, 0.2f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(propertyValuesHolderOfFloat, "ofFloat(...)");
            propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.8f, 0.6f, 0.4f, 0.2f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(propertyValuesHolderOfFloat2, "ofFloat(...)");
            interpolatorCreate = PathInterpolatorCompat.create(1.0f, 1.0f, 0.0f, 0.0f);
            Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        } else {
            propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("scaleX", 0.0f, 0.2f, 0.4f, 0.6f, 0.8f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(propertyValuesHolderOfFloat, "ofFloat(...)");
            propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("scaleY", 0.0f, 0.2f, 0.4f, 0.6f, 0.8f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(propertyValuesHolderOfFloat2, "ofFloat(...)");
            interpolatorCreate = PathInterpolatorCompat.create(0.0f, 0.0f, 1.0f, 1.0f);
            Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(hSImageView, propertyValuesHolderOfFloat, propertyValuesHolderOfFloat2);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder.setInterpolator(interpolatorCreate);
        objectAnimatorOfPropertyValuesHolder.setDuration(300L);
        return objectAnimatorOfPropertyValuesHolder;
    }

    public static void LIZIZ(DataCenter dataCenter, C1806206vZ button, boolean z, boolean z2, int i) {
        ExtendedToolbarButton.NetworkIcon networkIcon;
        Object obj;
        String str;
        ExtendedToolbarButton.NetworkIcon networkIcon2;
        String str2;
        ExtendedToolbarButton.NetworkIcon networkIcon3;
        Intrinsics.checkNotNullParameter(button, "button");
        ExtendedToolbarButton extendedToolbarButton = button.a;
        Long lValueOf = null;
        if ((extendedToolbarButton instanceof ExtendedToolbarButton.NetworkIcon) && (networkIcon = (ExtendedToolbarButton.NetworkIcon) extendedToolbarButton) != null && networkIcon.r == TempStateAreaReachMessage.ELEM_TYPE.OPEN_GAME.type) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("game_name", button.g);
            ExtendedToolbarButton extendedToolbarButton2 = button.a;
            if ((extendedToolbarButton2 instanceof ExtendedToolbarButton.NetworkIcon) && (networkIcon3 = (ExtendedToolbarButton.NetworkIcon) extendedToolbarButton2) != null) {
                lValueOf = Long.valueOf(networkIcon3.q);
            }
            linkedHashMap.put("game_id", String.valueOf(lValueOf));
            linkedHashMap.put("position", String.valueOf(i));
            String str3 = "0";
            if (!z) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("if_started_by_anchor", obj);
            linkedHashMap.put("if_in_collection", ProfileManager.VERSION);
            if (((ExtendedToolbarButton.NetworkIcon) button.a).k) {
                str3 = ProfileManager.VERSION;
            }
            linkedHashMap.put("if_with_notification", str3);
            if (z2) {
                str = "in_gray";
            } else {
                str = LiveAudienceAvatarConfig.DEFAULT;
            }
            linkedHashMap.put("status", str);
            ExtendedToolbarButton extendedToolbarButton3 = button.a;
            if ((extendedToolbarButton3 instanceof ExtendedToolbarButton.NetworkIcon) && (networkIcon2 = (ExtendedToolbarButton.NetworkIcon) extendedToolbarButton3) != null && (str2 = networkIcon2.s) != null) {
                linkedHashMap.put("game_category", str2);
            }
            if (dataCenter != null) {
                linkedHashMap.put("room_live_type", String.valueOf(C1951107dq.LIZ()));
            }
            C2359291HGy.LIZLLL().sendLog("livesdk_live_game_audience_more_panel_game_show", linkedHashMap, C274780Aj3.class, Room.class);
        }
    }
}
