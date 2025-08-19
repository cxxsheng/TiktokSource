package Y;

import X.C0XOL;
import X.C0XRK;
import X.C1056400dUJ;
import X.C834210WhE;
import X.C847660X6z;
import X.InterfaceC829820Wa9;
import X.InterfaceC840790Wrq;
import Y.ACListenerS547S0100000_20;
import android.content.DialogInterface;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.EditText;
import android.widget.PopupWindow;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.commentfeed.widget.VideoPlaySeekBar;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.activity.CGMidShellActivity;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.yz.view.CoordinateTextView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.comment.audiocomment.keyboard.AudioCommentRecordBtnModule2;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate.starevaluate.RatingBarWithMinStar;
import com.ss.android.ugc.aweme.commercialize.profile.impl.ui.AdAuthBottomSheetDialog;
import com.ss.android.ugc.aweme.common.ui.DoubleCheckDialog;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.emoji.store.emoji.EmojiDetailActivity;
import com.ss.android.ugc.aweme.following.group.FollowGroupSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.floatbutton.BasicFloatButtonUI;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleMoreMyBtnNew;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.teen.albumfeed.ui.view.AlbumPortraitPanel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class ATListenerS626S0100000_20 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            case 7:
                return onTouch$7(this, view, motionEvent);
            case 8:
                return onTouch$8(this, view, motionEvent);
            case 9:
                return onTouch$9(this, view, motionEvent);
            case 10:
                return onTouch$10(this, view, motionEvent);
            case 11:
                return onTouch$11(this, view, motionEvent);
            case 12:
                return onTouch$12(this, view, motionEvent);
            case 13:
                return onTouch$13(this, view, motionEvent);
            case 14:
                return onTouch$14(this, view, motionEvent);
            case 15:
                return onTouch$15(this, view, motionEvent);
            case 16:
                return onTouch$16(this, view, motionEvent);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return onTouch$17(this, view, motionEvent);
            case 18:
                return onTouch$18(this, view, motionEvent);
            case 19:
                return onTouch$19(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS626S0100000_20(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$0(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) {
        ((C834210WhE) aTListenerS626S0100000_20.l0).e.getParent().requestDisallowInterceptTouchEvent(true);
        return false;
    }

    public static final boolean onTouch$12(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) {
        return ((GestureDetector) aTListenerS626S0100000_20.l0).onTouchEvent(motionEvent);
    }

    public static final boolean onTouch$2(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) {
        ((CGMidShellActivity) aTListenerS626S0100000_20.l0).finish();
        return true;
    }

    public static final boolean onTouch$10(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            ((TextView) ((FollowGroupSelectFragment) aTListenerS626S0100000_20.l0)._$_findCachedViewById(R.id.et_search_kw)).setCursorVisible(true);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$15(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 4) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss((PopupWindow) aTListenerS626S0100000_20.l0);
            return true;
        }
        return false;
    }

    public static final boolean onTouch$11(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() != 1 && numValueOf.intValue() != 3) {
                if (numValueOf.intValue() == 0) {
                    ((BasicFloatButtonUI) aTListenerS626S0100000_20.l0).setBtnPressColor();
                    return false;
                }
                return false;
            }
            ((BasicFloatButtonUI) aTListenerS626S0100000_20.l0).restoreBtnColor();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$17(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) {
        int rawX;
        int rawY;
        AlbumPortraitPanel albumPortraitPanel = (AlbumPortraitPanel) aTListenerS626S0100000_20.l0;
        RelativeLayout relativeLayout = (RelativeLayout) albumPortraitPanel.findViewById(R.id.afy);
        if (motionEvent != null) {
            rawX = (int) motionEvent.getRawX();
            rawY = (int) motionEvent.getRawY();
        } else {
            rawX = 0;
            rawY = 0;
        }
        albumPortraitPanel.isTouchPointInTitleView = albumPortraitPanel.isTouchPointInView(relativeLayout, rawX, rawY);
        AlbumPortraitPanel albumPortraitPanel2 = (AlbumPortraitPanel) aTListenerS626S0100000_20.l0;
        if (albumPortraitPanel2.isTouchPointInTitleView) {
            View viewFindViewById = albumPortraitPanel2.findViewById(R.id.ahc);
            final AlbumPortraitPanel albumPortraitPanel3 = (AlbumPortraitPanel) aTListenerS626S0100000_20.l0;
            TimonTransmit.android_view_View_post(viewFindViewById, new Runnable() { // from class: X.0WWL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(albumPortraitPanel3.findViewById(R.id.ehu));
                    Intrinsics.checkNotNullExpressionValue(bottomSheetBehaviorFrom, "from(...)");
                    bottomSheetBehaviorFrom.setHideable(true);
                }
            });
        }
        return false;
    }

    public static final boolean onTouch$4(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    return true;
                }
            } else if (Math.abs(motionEvent.getX() - ((RatingBarWithMinStar) aTListenerS626S0100000_20.l0).a) > 10.0f) {
                return true;
            }
            return false;
        }
        ((RatingBarWithMinStar) aTListenerS626S0100000_20.l0).a = motionEvent.getX();
        return false;
    }

    public static final boolean onTouch$5(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) {
        Drawable drawableMutate;
        Drawable background;
        if (view != null && (background = view.getBackground()) != null) {
            drawableMutate = background.mutate();
        } else {
            drawableMutate = null;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if ((action == 1 || action == 3) && drawableMutate != null) {
                ((AdAuthBottomSheetDialog) aTListenerS626S0100000_20.l0).doDrawableAlpha(drawableMutate, 255, 0);
                return false;
            }
        } else if (drawableMutate != null) {
            ((AdAuthBottomSheetDialog) aTListenerS626S0100000_20.l0).doDrawableAlpha(drawableMutate, 0, 255);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$6(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) {
        Drawable drawableMutate;
        Drawable background;
        if (view != null && (background = view.getBackground()) != null) {
            drawableMutate = background.mutate();
        } else {
            drawableMutate = null;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if ((action == 1 || action == 3) && drawableMutate != null) {
                ((DoubleCheckDialog) aTListenerS626S0100000_20.l0).doDrawableAlpha(drawableMutate, 255, 0);
                return false;
            }
        } else if (drawableMutate != null) {
            ((DoubleCheckDialog) aTListenerS626S0100000_20.l0).doDrawableAlpha(drawableMutate, 0, 255);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$9(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((EmojiDetailActivity) aTListenerS626S0100000_20.l0).X3().setAlpha(0.75f);
            return false;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return false;
        }
        ((EmojiDetailActivity) aTListenerS626S0100000_20.l0).X3().setAlpha(1.0f);
        return false;
    }

    public static final boolean onTouch$1(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) {
        Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect((VideoPlaySeekBar) aTListenerS626S0100000_20.l0, rect);
        if (motionEvent.getAction() == 0 && (motionEvent.getX() < rect.left || motionEvent.getX() > rect.right)) {
            return false;
        }
        float fHeight = rect.top + (rect.height() / 2.0f);
        float x = motionEvent.getX() - rect.left;
        if (x < 0.0f) {
            x = 0.0f;
        } else if (x > rect.width()) {
            x = rect.width();
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent.getDownTime(), motionEvent.getEventTime(), motionEvent.getAction(), x, fHeight, motionEvent.getMetaState());
        VideoPlaySeekBar videoPlaySeekBar = (VideoPlaySeekBar) aTListenerS626S0100000_20.l0;
        Intrinsics.checkNotNull(motionEventObtain);
        return videoPlaySeekBar.onTouchEvent(motionEventObtain);
    }

    public static final boolean onTouch$13(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        C0XRK c0xrk;
        MoleMoreMyBtnNew moleMoreMyBtnNew = (MoleMoreMyBtnNew) aTListenerS626S0100000_20.l0;
        Intrinsics.checkNotNull(view);
        moleMoreMyBtnNew.getClass();
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                C0XOL.LIZIZ.LJIIZILJ();
                InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
                if ((homeSideBarAbility instanceof C0XRK) && (c0xrk = (C0XRK) homeSideBarAbility) != null) {
                    c0xrk.Y1();
                    return false;
                }
                return false;
            }
            if (numValueOf.intValue() == 2) {
                if (moleMoreMyBtnNew.LJIL(view, motionEvent.getX(), motionEvent.getY(), moleMoreMyBtnNew.f11840m)) {
                    return false;
                }
                C0XOL.LIZIZ.LJIIIIZZ();
                return false;
            }
            if (numValueOf.intValue() != 3) {
                return false;
            }
            C0XOL.LIZIZ.LJIIIIZZ();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$14(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        MoleMoreMyBtnNew moleMoreMyBtnNew = (MoleMoreMyBtnNew) aTListenerS626S0100000_20.l0;
        Intrinsics.checkNotNull(view);
        moleMoreMyBtnNew.getClass();
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                C0XOL.LIZIZ.LJIIZILJ();
                return false;
            }
            if (numValueOf.intValue() == 2) {
                if (moleMoreMyBtnNew.LJIL(view, motionEvent.getX(), motionEvent.getY(), moleMoreMyBtnNew.f11840m)) {
                    return false;
                }
                C0XOL.LIZIZ.LJIIIIZZ();
                return false;
            }
            if (numValueOf.intValue() != 3) {
                return false;
            }
            C0XOL.LIZIZ.LJIIIIZZ();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$18(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (motionEvent.getAction() == 0) {
            try {
                Field declaredField = TextView.class.getDeclaredField("mEditor");
                Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
                declaredField.setAccessible(true);
                Object obj = declaredField.get((EditText) aTListenerS626S0100000_20.l0);
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.widget.Editor");
                Field declaredField2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mInsertionControllerEnabled");
                Intrinsics.checkNotNullExpressionValue(declaredField2, "getDeclaredField(...)");
                declaredField2.setAccessible(true);
                Boolean bool = Boolean.FALSE;
                declaredField2.set(obj, bool);
                Field declaredField3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mSelectionControllerEnabled");
                Intrinsics.checkNotNullExpressionValue(declaredField3, "getDeclaredField(...)");
                declaredField3.setAccessible(true);
                declaredField3.set(obj, bool);
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pro1.wid.TeenUnderlineEditText$disableCopyAndPaste$1", "oto", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return false;
    }

    public static final boolean onTouch$3(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) {
        InterfaceC840790Wrq interfaceC840790Wrq;
        Boolean boolValueOf;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            ((AudioCommentRecordBtnModule2) aTListenerS626S0100000_20.l0).o = false;
        }
        final AudioCommentRecordBtnModule2 audioCommentRecordBtnModule2 = (AudioCommentRecordBtnModule2) aTListenerS626S0100000_20.l0;
        if (!audioCommentRecordBtnModule2.n) {
            if (audioCommentRecordBtnModule2.o) {
                return false;
            }
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(audioCommentRecordBtnModule2.e.b, TokenCert.Companion.with("bpea-comment_audio_record"));
            ezPermissionRequestBuilderWith.permissions("android.permission.RECORD_AUDIO");
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0Wrr
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List<String> list, List<String> list2) {
                    AudioCommentRecordBtnModule2 audioCommentRecordBtnModule22 = audioCommentRecordBtnModule2;
                    audioCommentRecordBtnModule22.n = z;
                    if (!z) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(audioCommentRecordBtnModule22.e.b, R.style.Theme_AppCompat_Light_Dialog_Alert);
                        builder.setTitle(R.string.__res_0x7f110930);
                        String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11092e);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        AhaUtil.Companion.getClass();
                        String str = String.format(string, Arrays.copyOf(new Object[]{C840820Wrt.LIZ().getStringAppName()}, 1));
                        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                        builder.setMessage(str);
                        builder.setPositiveButton(R.string.__res_0x7f110a32, new ACListenerS547S0100000_20(audioCommentRecordBtnModule22, 7));
                        builder.setNegativeButton(R.string.__res_0x7f1109e3, new DialogInterface.OnClickListener() { // from class: X.0Wrs
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.cancel();
                            }
                        });
                        AlertDialog alertDialogCreate = builder.create();
                        Intrinsics.checkNotNullExpressionValue(alertDialogCreate, "create(...)");
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialogCreate);
                    }
                }
            });
            ((AudioCommentRecordBtnModule2) aTListenerS626S0100000_20.l0).o = true;
            return false;
        }
        Intrinsics.checkNotNull(view);
        Intrinsics.checkNotNull(motionEvent);
        Fragment fragment = audioCommentRecordBtnModule2.e.e;
        if (fragment == null || (interfaceC840790Wrq = (InterfaceC840790Wrq) C1056400dUJ.LIZ(InterfaceC840790Wrq.class, fragment)) == null || (boolValueOf = Boolean.valueOf(interfaceC840790Wrq.bq0(motionEvent, view))) == null) {
            return false;
        }
        return boolValueOf.booleanValue();
    }

    public static final boolean onTouch$7(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (motionEvent.getAction() == 0) {
            try {
                Field declaredField = TextView.class.getDeclaredField("mEditor");
                Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
                declaredField.setAccessible(true);
                Object obj = declaredField.get((EditText) aTListenerS626S0100000_20.l0);
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.widget.Editor");
                Field declaredField2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mInsertionControllerEnabled");
                Intrinsics.checkNotNullExpressionValue(declaredField2, "getDeclaredField(...)");
                declaredField2.setAccessible(true);
                Boolean bool = Boolean.FALSE;
                declaredField2.set(obj, bool);
                Field declaredField3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mSelectionControllerEnabled");
                Intrinsics.checkNotNullExpressionValue(declaredField3, "getDeclaredField(...)");
                declaredField3.setAccessible(true);
                declaredField3.set(obj, bool);
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.wid.TeenRoundRectPasswordEditText$disableCopyAndPaste$1", "oto", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return false;
    }

    public static final boolean onTouch$8(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (motionEvent.getAction() == 0) {
            try {
                Field declaredField = TextView.class.getDeclaredField("mEditor");
                Intrinsics.checkNotNullExpressionValue(declaredField, "getDeclaredField(...)");
                declaredField.setAccessible(true);
                Object obj = declaredField.get((EditText) aTListenerS626S0100000_20.l0);
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.widget.Editor");
                Field declaredField2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mInsertionControllerEnabled");
                Intrinsics.checkNotNullExpressionValue(declaredField2, "getDeclaredField(...)");
                declaredField2.setAccessible(true);
                Boolean bool = Boolean.FALSE;
                declaredField2.set(obj, bool);
                Field declaredField3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredField("mSelectionControllerEnabled");
                Intrinsics.checkNotNullExpressionValue(declaredField3, "getDeclaredField(...)");
                declaredField3.setAccessible(true);
                declaredField3.set(obj, bool);
                return false;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.wid.TeenUnderlineEditText$disableCopyAndPaste$1", "oto", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return false;
    }

    public static final boolean onTouch$16(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View p0, MotionEvent event) {
        List<RectF> list;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action == 2 && (list = ((TextStickerInputLayoutV3) aTListenerS626S0100000_20.l0).P.LIZIZ) != null) {
                    Iterator it = ((ArrayList) list).iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (C847660X6z.LIZJ((RectF) next, event)) {
                            return true;
                        }
                        i = i2;
                    }
                }
            } else {
                List<RectF> list2 = ((TextStickerInputLayoutV3) aTListenerS626S0100000_20.l0).P.LIZIZ;
                if (list2 != null) {
                    Iterator it2 = ((ArrayList) list2).iterator();
                    int i3 = 0;
                    while (it2.hasNext()) {
                        Object next2 = it2.next();
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (C847660X6z.LIZJ((RectF) next2, event)) {
                            return true;
                        }
                        i3 = i4;
                    }
                }
                TextStickerEditText mEditText = ((TextStickerInputLayoutV3) aTListenerS626S0100000_20.l0).getMEditText();
                if (mEditText != null) {
                    mEditText.performClick();
                }
            }
        } else {
            TextStickerInputLayoutV3 textStickerInputLayoutV3 = (TextStickerInputLayoutV3) aTListenerS626S0100000_20.l0;
            List<RectF> list3 = textStickerInputLayoutV3.P.LIZIZ;
            if (list3 != null) {
                Iterator it3 = ((ArrayList) list3).iterator();
                int i5 = 0;
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    if (C847660X6z.LIZJ((RectF) next3, event)) {
                        textStickerInputLayoutV3.P.LIZLLL = i5;
                        textStickerInputLayoutV3.invalidate();
                        return true;
                    }
                    i5 = i6;
                }
            }
        }
        ((TextStickerInputLayoutV3) aTListenerS626S0100000_20.l0).invalidate();
        return false;
    }

    public static final boolean onTouch$19(ATListenerS626S0100000_20 aTListenerS626S0100000_20, View view, MotionEvent motionEvent) {
        CoordinateTextView coordinateTextView = (CoordinateTextView) aTListenerS626S0100000_20.l0;
        if (coordinateTextView.d == null) {
            coordinateTextView.d = CoordinateTextView.LIZ(coordinateTextView.getParent());
        }
        if (((CoordinateTextView) aTListenerS626S0100000_20.l0).d == null) {
            return false;
        }
        boolean z = true;
        if (motionEvent.getAction() == 0) {
            ((CoordinateTextView) aTListenerS626S0100000_20.l0).c = motionEvent.getY();
            ((CoordinateTextView) aTListenerS626S0100000_20.l0).d.requestDisallowInterceptTouchEvent(true);
            return false;
        }
        if (((CoordinateTextView) aTListenerS626S0100000_20.l0).canScrollVertically(1)) {
            CoordinateTextView coordinateTextView2 = (CoordinateTextView) aTListenerS626S0100000_20.l0;
            ViewParent viewParent = coordinateTextView2.d;
            if (coordinateTextView2.b == 0 && motionEvent.getY() >= ((CoordinateTextView) aTListenerS626S0100000_20.l0).c) {
                z = false;
            }
            viewParent.requestDisallowInterceptTouchEvent(z);
            return false;
        }
        if (((CoordinateTextView) aTListenerS626S0100000_20.l0).canScrollVertically(-1)) {
            CoordinateTextView coordinateTextView3 = (CoordinateTextView) aTListenerS626S0100000_20.l0;
            ViewParent viewParent2 = coordinateTextView3.d;
            if (coordinateTextView3.b == coordinateTextView3.a && motionEvent.getY() <= ((CoordinateTextView) aTListenerS626S0100000_20.l0).c) {
                z = false;
            }
            viewParent2.requestDisallowInterceptTouchEvent(z);
            return false;
        }
        ((CoordinateTextView) aTListenerS626S0100000_20.l0).d.requestDisallowInterceptTouchEvent(false);
        return false;
    }
}
