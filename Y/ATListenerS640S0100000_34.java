package Y;

import X.AbstractC1651980syv;
import X.AbstractC1747980vTl;
import X.C1710570uVQ;
import X.C1739830vGc;
import X.C1742730vLI;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.ScrollView;
import androidx.core.view.GestureDetectorCompat;
import androidx.core.view.MotionEventCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.page.small.SmallEmoticonHolder;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.pop.SmallEmojiPopHelper;
import com.ss.android.ugc.aweme.emoji.store.detail.EmojiResourcesDetailActivity;
import com.ss.android.ugc.aweme.emoji.store.store.search.ui.EmojiStoreSearchActivity;
import com.ss.android.ugc.aweme.im.business.chat.feature.audio.ui.AudioTouchUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.autoemoji.AutoEmojiUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.emojihorizontal.gifreply.GifRecomReplyUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.drawer.InputDrawerUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputUI;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.DiscoverEmoticonFragment;
import com.ss.android.ugc.aweme.im.business.chat.feature.searchemoji.SearchEmojiFragment;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.basic.AvatarCellUI;
import com.ss.android.ugc.aweme.im.business.refmsgpage.RefMsgDetailActivity;
import com.ss.android.ugc.aweme.im.format.rips.audio.FormatAudioUI;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.textd.TextRefLiveViewHolder;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.widget.SearchableEditText;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes29.dex */
public class ATListenerS640S0100000_34 implements View.OnTouchListener {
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
            case 20:
                return onTouch$20(this, view, motionEvent);
            case 21:
                return onTouch$21(this, view, motionEvent);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return onTouch$22(this, view, motionEvent);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return onTouch$23(this, view, motionEvent);
            case 24:
                return onTouch$24(this, view, motionEvent);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return onTouch$25(this, view, motionEvent);
            case 26:
                return onTouch$26(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS640S0100000_34(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$14(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        return ((AvatarCellUI) aTListenerS640S0100000_34.l0).getAvatarGestureDetector().onTouchEvent(motionEvent);
    }

    public static final boolean onTouch$15(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        return ((View.OnTouchListener) aTListenerS640S0100000_34.l0).onTouch(view, motionEvent);
    }

    public static final boolean onTouch$16(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = ((C1710570uVQ) aTListenerS640S0100000_34.l0).q;
        if (onTouchListener != null) {
            return onTouchListener.onTouch(view, motionEvent);
        }
        return false;
    }

    public static final boolean onTouch$17(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        return ((GestureDetectorCompat) aTListenerS640S0100000_34.l0).onTouchEvent(motionEvent);
    }

    public static final boolean onTouch$21(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        return ((GestureDetector) aTListenerS640S0100000_34.l0).onTouchEvent(motionEvent);
    }

    public static final boolean onTouch$22(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        ((TextRefLiveViewHolder) aTListenerS640S0100000_34.l0).e5.onTouch(view, motionEvent);
        return true;
    }

    public static final boolean onTouch$23(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        return ((GestureDetector) aTListenerS640S0100000_34.l0).onTouchEvent(motionEvent);
    }

    public static final boolean onTouch$24(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        return ((GestureDetector) aTListenerS640S0100000_34.l0).onTouchEvent(motionEvent);
    }

    public static final boolean onTouch$3(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        KeyboardUtils.dismissKeyboard(((EmojiStoreSearchActivity) aTListenerS640S0100000_34.l0).Y3());
        return false;
    }

    public static final boolean onTouch$4(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        KeyboardUtils.dismissKeyboard(((EmojiStoreSearchActivity) aTListenerS640S0100000_34.l0).Y3());
        return false;
    }

    public static final boolean onTouch$5(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        KeyboardUtils.dismissKeyboard(((EmojiStoreSearchActivity) aTListenerS640S0100000_34.l0).Y3());
        return false;
    }

    public static final boolean onTouch$6(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        KeyboardUtils.dismissKeyboard(((EmojiStoreSearchActivity) aTListenerS640S0100000_34.l0).Y3());
        return false;
    }

    public static final boolean onTouch$7(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        return ((AudioTouchUI) aTListenerS640S0100000_34.l0).getLogic().onTouchDragEvent(view, motionEvent);
    }

    public static final boolean onTouch$8(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        AutoEmojiUI autoEmojiUI = (AutoEmojiUI) aTListenerS640S0100000_34.l0;
        Intrinsics.checkNotNull(motionEvent);
        return autoEmojiUI.onPanelTouch(motionEvent);
    }

    public static final boolean onTouch$9(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        GifRecomReplyUI gifRecomReplyUI = (GifRecomReplyUI) aTListenerS640S0100000_34.l0;
        Intrinsics.checkNotNull(motionEvent);
        return gifRecomReplyUI.onPanelTouch(motionEvent);
    }

    public static final boolean onTouch$0(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        return ((AbstractC1651980syv) aTListenerS640S0100000_34.l0).LJJ(event, v);
    }

    public static final boolean onTouch$12(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        BottomSheetBehavior<View> bottomSheetBehavior;
        if (motionEvent.getAction() == 1 && (bottomSheetBehavior = ((DiscoverEmoticonFragment) aTListenerS640S0100000_34.l0).getBottomSheetBehavior()) != null) {
            bottomSheetBehavior.setState(3);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$13(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        BottomSheetBehavior<View> bottomSheetBehavior;
        if (motionEvent.getAction() == 1 && (bottomSheetBehavior = ((SearchEmojiFragment) aTListenerS640S0100000_34.l0).getBottomSheetBehavior()) != null) {
            bottomSheetBehavior.setState(3);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$20(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        IMLog.i(((FormatAudioUI) aTListenerS640S0100000_34.l0).TAG, "intercept other click when recording");
        return ((FormatAudioUI) aTListenerS640S0100000_34.l0).isRecording;
    }

    public static final boolean onTouch$10(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        SearchableEditText searchableEditTextM868getEditText;
        if (Intrinsics.areEqual(view, ((InputDrawerUI) aTListenerS640S0100000_34.l0).m868getEditText()) && motionEvent.getAction() == 0 && (searchableEditTextM868getEditText = ((InputDrawerUI) aTListenerS640S0100000_34.l0).m868getEditText()) != null) {
            searchableEditTextM868getEditText.requestFocus();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$11(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        SearchableEditText searchableEditTextM869getEditText;
        if (Intrinsics.areEqual(view, ((InputUI) aTListenerS640S0100000_34.l0).m869getEditText()) && motionEvent.getAction() == 0 && (searchableEditTextM869getEditText = ((InputUI) aTListenerS640S0100000_34.l0).m869getEditText()) != null) {
            searchableEditTextM869getEditText.requestFocus();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$18(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((RefMsgDetailActivity) aTListenerS640S0100000_34.l0).f = motionEvent.getX();
            return false;
        }
        if (motionEvent.getAction() != 2) {
            return false;
        }
        float x = motionEvent.getX();
        RefMsgDetailActivity refMsgDetailActivity = (RefMsgDetailActivity) aTListenerS640S0100000_34.l0;
        if (x - refMsgDetailActivity.f <= ((Number) refMsgDetailActivity.i.getValue()).floatValue()) {
            return false;
        }
        ((RefMsgDetailActivity) aTListenerS640S0100000_34.l0).finish();
        return false;
    }

    public static final boolean onTouch$2(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((EmojiResourcesDetailActivity) aTListenerS640S0100000_34.l0).X3().setAlpha(0.75f);
            return false;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return false;
        }
        ((EmojiResourcesDetailActivity) aTListenerS640S0100000_34.l0).X3().setAlpha(1.0f);
        return false;
    }

    public static final boolean onTouch$26(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((C1742730vLI) aTListenerS640S0100000_34.l0).f.setAlpha(0.75f);
            return false;
        }
        if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
            return false;
        }
        ((C1742730vLI) aTListenerS640S0100000_34.l0).f.setAlpha(1.0f);
        return false;
    }

    public static final boolean onTouch$19(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((RefMsgDetailActivity) aTListenerS640S0100000_34.l0).f = motionEvent.getX();
        } else if (motionEvent.getAction() == 2) {
            float x = motionEvent.getX();
            RefMsgDetailActivity refMsgDetailActivity = (RefMsgDetailActivity) aTListenerS640S0100000_34.l0;
            if (x - refMsgDetailActivity.f > ((Number) refMsgDetailActivity.i.getValue()).floatValue() - 10) {
                ((ScrollView) ((RefMsgDetailActivity) aTListenerS640S0100000_34.l0).d.getValue()).requestDisallowInterceptTouchEvent(true);
                return false;
            }
        } else if (motionEvent.getAction() == 1) {
            ((ScrollView) ((RefMsgDetailActivity) aTListenerS640S0100000_34.l0).d.getValue()).requestDisallowInterceptTouchEvent(false);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$1(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) {
        View viewFindChildViewUnder;
        RecyclerView recyclerViewI2;
        Integer numValueOf;
        int iIntValue;
        BaseAdapter baseAdapter;
        List<T> list;
        List<T> list2;
        BaseEmoji baseEmoji;
        Integer num;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        RecyclerView recyclerView;
        BaseEmoji baseEmoji2 = ((SmallEmoticonHolder) aTListenerS640S0100000_34.l0).c;
        if (baseEmoji2 != null && !TextUtils.isEmpty(baseEmoji2.getText())) {
            if (motionEvent.getAction() != 1 && motionEvent.getAction() != 3) {
                if (motionEvent.getAction() == 2) {
                    SmallEmoticonHolder smallEmoticonHolder = (SmallEmoticonHolder) aTListenerS640S0100000_34.l0;
                    if (smallEmoticonHolder.f) {
                        Intrinsics.checkNotNull(motionEvent);
                        int rawX = (int) motionEvent.getRawX();
                        int rawY = (int) motionEvent.getRawY();
                        int[] iArr = new int[2];
                        RecyclerView recyclerViewI22 = smallEmoticonHolder.i2();
                        if (recyclerViewI22 != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(recyclerViewI22, iArr);
                        }
                        int i = rawX - iArr[0];
                        int i2 = rawY - iArr[1];
                        RecyclerView recyclerViewI23 = smallEmoticonHolder.i2();
                        RecyclerView.Adapter adapter = null;
                        if (recyclerViewI23 != null && (viewFindChildViewUnder = recyclerViewI23.findChildViewUnder(i, i2)) != null && (recyclerViewI2 = smallEmoticonHolder.i2()) != null && (numValueOf = Integer.valueOf(recyclerViewI2.getChildAdapterPosition(viewFindChildViewUnder))) != null && (iIntValue = numValueOf.intValue()) >= 0) {
                            ViewParent parent = smallEmoticonHolder.itemView.getParent();
                            if ((parent instanceof RecyclerView) && (recyclerView = (RecyclerView) parent) != null) {
                                adapter = recyclerView.getAdapter();
                            }
                            if ((adapter instanceof C1739830vGc) && (baseAdapter = (BaseAdapter) adapter) != null && (list = baseAdapter.mItems) != 0 && iIntValue < list.size() && (list2 = baseAdapter.mItems) != 0 && (baseEmoji = (BaseEmoji) list2.get(iIntValue)) != null && ((num = smallEmoticonHolder.e) == null || iIntValue != num.intValue())) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("small EmoticonHolder2 event.action =");
                                sb.append(motionEvent.getAction());
                                IMLog.LIZIZ("smallEmojiPopRSM", StringBuilderCache.release(sb));
                                smallEmoticonHolder.e = Integer.valueOf(iIntValue);
                                SmallEmojiPopHelper smallEmojiPopHelper = smallEmoticonHolder.a.LJIJI;
                                if (smallEmojiPopHelper.LJ().isShowing()) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(smallEmojiPopHelper.LJ());
                                }
                                if (viewFindChildViewUnder != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindChildViewUnder, R.id.hl3)) != null) {
                                    smallEmoticonHolder.a.LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, iIntValue, baseEmoji);
                                }
                            }
                        }
                    }
                }
            } else {
                SmallEmojiPopHelper smallEmojiPopHelper2 = ((SmallEmoticonHolder) aTListenerS640S0100000_34.l0).a.LJIJI;
                if (smallEmojiPopHelper2.LJ().isShowing()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(smallEmojiPopHelper2.LJ());
                }
                ((SmallEmoticonHolder) aTListenerS640S0100000_34.l0).j2(true);
                return false;
            }
        }
        return false;
    }

    public static final boolean onTouch$25(ATListenerS640S0100000_34 aTListenerS640S0100000_34, View view, MotionEvent motionEvent) throws JSONException {
        int i;
        int i2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        if (!((AbstractC1747980vTl) aTListenerS640S0100000_34.l0).LJJIIJZLJL) {
            IMLog2.LIZ(IMModuleTag.STREAK_PET, "zyh ttt 升级不可以move中", null);
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    AbstractC1747980vTl abstractC1747980vTl = (AbstractC1747980vTl) aTListenerS640S0100000_34.l0;
                    float rawX = motionEvent.getRawX();
                    float rawY = motionEvent.getRawY();
                    WindowManager.LayoutParams layoutParams = abstractC1747980vTl.LJFF;
                    int i3 = layoutParams.x;
                    float f = abstractC1747980vTl.LJIIJJI;
                    if (f < 0.0f) {
                        i = 0;
                    } else {
                        i = (int) (rawX - f);
                    }
                    layoutParams.x = i3 + i;
                    int i4 = layoutParams.y;
                    float f2 = abstractC1747980vTl.LJIIL;
                    if (f2 < 0.0f) {
                        i2 = 0;
                    } else {
                        i2 = (int) (rawY - f2);
                    }
                    layoutParams.y = i4 + i2;
                    abstractC1747980vTl.LJIJ(abstractC1747980vTl.LJ, layoutParams);
                    AbstractC1747980vTl abstractC1747980vTl2 = (AbstractC1747980vTl) aTListenerS640S0100000_34.l0;
                    float f3 = abstractC1747980vTl2.LJIIIZ;
                    float rawX2 = motionEvent.getRawX();
                    motionEvent.getRawY();
                    if (Math.abs(((int) f3) - ((int) rawX2)) > ((int) UIUtils.dip2Px(abstractC1747980vTl2.LIZ, abstractC1747980vTl2.LJJ))) {
                        if (!((AbstractC1747980vTl) aTListenerS640S0100000_34.l0).LJIILIIL) {
                            IMModuleTag iMModuleTag = IMModuleTag.STREAK_PET;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("zyh ttt float1 action_move ");
                            sb.append(motionEvent.getRawX());
                            sb.append(' ');
                            sb.append(motionEvent.getRawY());
                            IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                            ((AbstractC1747980vTl) aTListenerS640S0100000_34.l0).LJIJI(motionEvent.getRawX(), motionEvent.getRawY(), "action_move");
                            ((AbstractC1747980vTl) aTListenerS640S0100000_34.l0).LJIILJJIL = false;
                        }
                        ((AbstractC1747980vTl) aTListenerS640S0100000_34.l0).LJIILIIL = true;
                    }
                    ((AbstractC1747980vTl) aTListenerS640S0100000_34.l0).LJIIJJI = motionEvent.getRawX();
                    ((AbstractC1747980vTl) aTListenerS640S0100000_34.l0).LJIIL = motionEvent.getRawY();
                }
            } else {
                IMModuleTag iMModuleTag2 = IMModuleTag.STREAK_PET;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("zyh ttt float action_up ");
                sb2.append(motionEvent.getRawX());
                sb2.append(' ');
                sb2.append(motionEvent.getRawY());
                IMLog2.LIZ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                ((AbstractC1747980vTl) aTListenerS640S0100000_34.l0).LJIJI(motionEvent.getRawX(), motionEvent.getRawY(), "action_up");
                AbstractC1747980vTl abstractC1747980vTl3 = (AbstractC1747980vTl) aTListenerS640S0100000_34.l0;
                abstractC1747980vTl3.LJIILIIL = false;
                abstractC1747980vTl3.LJIIJJI = motionEvent.getRawX();
                ((AbstractC1747980vTl) aTListenerS640S0100000_34.l0).LJIIL = motionEvent.getRawY();
                ((AbstractC1747980vTl) aTListenerS640S0100000_34.l0).LJIJ = System.currentTimeMillis();
                final AbstractC1747980vTl abstractC1747980vTl4 = (AbstractC1747980vTl) aTListenerS640S0100000_34.l0;
                if (Math.abs(abstractC1747980vTl4.LJIIIZ - abstractC1747980vTl4.LJIIJJI) < abstractC1747980vTl4.LJIJJ && Math.abs(abstractC1747980vTl4.LJIIJ - abstractC1747980vTl4.LJIIL) < abstractC1747980vTl4.LJIJJ && abstractC1747980vTl4.LJIJ - abstractC1747980vTl4.LJIIZILJ < abstractC1747980vTl4.LJIL) {
                    if (abstractC1747980vTl4.LJI()) {
                        long j = abstractC1747980vTl4.LJIJ - abstractC1747980vTl4.LJIJI;
                        long j2 = abstractC1747980vTl4.LJIJJLI;
                        if (j < j2) {
                            QmiHandler.removeCallbacksAndMessages2(abstractC1747980vTl4.LJIILL, null);
                            abstractC1747980vTl4.LJIILL.sendEmptyMessageDelayed(2, 0L);
                        } else {
                            abstractC1747980vTl4.LJIILL.sendEmptyMessageDelayed(1, j2);
                        }
                        abstractC1747980vTl4.LJIJI = abstractC1747980vTl4.LJIJ;
                    } else if (abstractC1747980vTl4.LJIILLIIL) {
                        abstractC1747980vTl4.LJIILLIIL = false;
                        abstractC1747980vTl4.LJIILL.post(new Runnable() { // from class: X.0vTp
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                AbstractC1747980vTl abstractC1747980vTl5 = abstractC1747980vTl4;
                                abstractC1747980vTl5.LJIIJ(abstractC1747980vTl5.LJ);
                                abstractC1747980vTl4.LJIILLIIL = true;
                            }
                        });
                    }
                }
                AbstractC1747980vTl abstractC1747980vTl5 = (AbstractC1747980vTl) aTListenerS640S0100000_34.l0;
                if (abstractC1747980vTl5.LIZLLL != 0) {
                    abstractC1747980vTl5.LJIILL(true, false, true);
                    return false;
                }
            }
            return false;
        }
        ((AbstractC1747980vTl) aTListenerS640S0100000_34.l0).LJIIIZ = motionEvent.getRawX();
        ((AbstractC1747980vTl) aTListenerS640S0100000_34.l0).LJIIJ = motionEvent.getRawY();
        ((AbstractC1747980vTl) aTListenerS640S0100000_34.l0).LJIIJJI = motionEvent.getRawX();
        ((AbstractC1747980vTl) aTListenerS640S0100000_34.l0).LJIIL = motionEvent.getRawY();
        ((AbstractC1747980vTl) aTListenerS640S0100000_34.l0).LJIIZILJ = System.currentTimeMillis();
        IMModuleTag iMModuleTag3 = IMModuleTag.STREAK_PET;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("zyh ttt float action_down ");
        sb3.append(motionEvent.getRawX());
        sb3.append(' ');
        sb3.append(motionEvent.getRawY());
        sb3.append(' ');
        sb3.append(motionEvent.getX());
        sb3.append(' ');
        sb3.append(motionEvent.getY());
        IMLog2.LIZ(iMModuleTag3, StringBuilderCache.release(sb3), null);
        ((AbstractC1747980vTl) aTListenerS640S0100000_34.l0).LJIJI(motionEvent.getRawX(), motionEvent.getRawY(), "action_down");
        return false;
    }
}
