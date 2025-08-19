package Y;

import X.C0HNO;
import X.C0K53;
import X.C0KVA;
import X.C0KVC;
import X.C533330Kp6;
import X.C693502gU;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import androidx.appcompat.widget.AppCompatEditText;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusicPlaylistEditActivity;
import com.ss.android.ugc.aweme.dsp.playlist.edit.MusicPlaylistTextEditActivity;
import com.ss.android.ugc.aweme.dsp.playpage.base.MDBasePlayerFragment;
import com.ss.android.ugc.aweme.im.ChooseFeature;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMOnceViewPictureFeedViewHolder;
import com.ss.android.ugc.aweme.im.sdk.msgdetail.feed.IMOnceViewVideoFeedViewHolder;
import com.ss.android.ugc.aweme.im.service.model.SenseExercisePicEnum;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.qrcode.view.LoadingDialog;
import com.ss.android.ugc.aweme.sticker.types.save_photo.SavePhotoStickerProcessorImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS141S1200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public class AObjectS150S0100000_12 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
        }
    }

    public AObjectS150S0100000_12(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$1(AObjectS150S0100000_12 aObjectS150S0100000_12, Object obj) {
        DmtToast.makeNeutralToast((MusicPlaylistEditActivity) aObjectS150S0100000_12.l0, (String) obj).show();
    }

    public static final void onChanged$5(AObjectS150S0100000_12 aObjectS150S0100000_12, Object obj) {
        UIUtils.displayToast(((MDBasePlayerFragment) aObjectS150S0100000_12.l0).getContext(), (String) obj);
    }

    public static final void onChanged$6(AObjectS150S0100000_12 aObjectS150S0100000_12, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            Context context = ((IMOnceViewPictureFeedViewHolder) aObjectS150S0100000_12.l0).d;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).finish();
        }
    }

    public static final void onChanged$7(AObjectS150S0100000_12 aObjectS150S0100000_12, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.FALSE)) {
            Context context = ((IMOnceViewVideoFeedViewHolder) aObjectS150S0100000_12.l0).d;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).finish();
        }
    }

    public static final void onChanged$8(AObjectS150S0100000_12 aObjectS150S0100000_12, Object obj) {
        Effect effect;
        SavePhotoStickerProcessorImpl savePhotoStickerProcessorImpl = (SavePhotoStickerProcessorImpl) aObjectS150S0100000_12.l0;
        savePhotoStickerProcessorImpl.LIZLLL = (List) obj;
        Context context = savePhotoStickerProcessorImpl.LJFF;
        if (context != null && (effect = savePhotoStickerProcessorImpl.LJ) != null) {
            savePhotoStickerProcessorImpl.LIZIZ(context, effect);
        }
    }

    public static final void onChanged$2(AObjectS150S0100000_12 aObjectS150S0100000_12, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((Dialog) ((MusicPlaylistEditActivity) aObjectS150S0100000_12.l0).q.getValue());
            ((LoadingDialog) ((MusicPlaylistEditActivity) aObjectS150S0100000_12.l0).q.getValue()).showLoading();
        } else {
            ((LoadingDialog) ((MusicPlaylistEditActivity) aObjectS150S0100000_12.l0).q.getValue()).dismiss();
        }
    }

    public static final void onChanged$3(AObjectS150S0100000_12 aObjectS150S0100000_12, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show((Dialog) ((MusicPlaylistTextEditActivity) aObjectS150S0100000_12.l0).n.getValue());
            ((LoadingDialog) ((MusicPlaylistTextEditActivity) aObjectS150S0100000_12.l0).n.getValue()).showLoading();
        } else {
            ((LoadingDialog) ((MusicPlaylistTextEditActivity) aObjectS150S0100000_12.l0).n.getValue()).dismiss();
        }
    }

    public static final void onChanged$4(AObjectS150S0100000_12 aObjectS150S0100000_12, Object obj) {
        Editable text;
        if (((Boolean) obj).booleanValue()) {
            MusicPlaylistTextEditActivity musicPlaylistTextEditActivity = (MusicPlaylistTextEditActivity) aObjectS150S0100000_12.l0;
            Intent intent = new Intent();
            AppCompatEditText appCompatEditText = (AppCompatEditText) ((MusicPlaylistTextEditActivity) aObjectS150S0100000_12.l0)._$_findCachedViewById(R.id.hwi);
            if (appCompatEditText != null) {
                text = appCompatEditText.getText();
            } else {
                text = null;
            }
            intent.putExtra("playlist_edit_result", String.valueOf(text));
            musicPlaylistTextEditActivity.setResult(-1, intent);
            ((MusicPlaylistTextEditActivity) aObjectS150S0100000_12.l0).finish();
            return;
        }
        DmtToast.makeNeutralToast((MusicPlaylistTextEditActivity) aObjectS150S0100000_12.l0, R.string.__res_0x7f11609c).show();
    }

    public static final void onChanged$0(AObjectS150S0100000_12 aObjectS150S0100000_12, Object obj) {
        Integer numValueOf;
        String str;
        String str2;
        String strLIZIZ;
        String strLIZ;
        String strLIZLLL;
        String strLIZ2;
        String string;
        long j;
        long j2;
        long j3;
        String str3;
        Boolean bool;
        Integer num = (Integer) obj;
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_MANGGUO_CARD;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("topicObserver change currentTopic = ");
        sb.append(num);
        IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
        IMGuessFacialFragment iMGuessFacialFragment = (IMGuessFacialFragment) aObjectS150S0100000_12.l0;
        if (!iMGuessFacialFragment.T2) {
            Map<String, List<Integer>> value = iMGuessFacialFragment.p2.getValue();
            String strLIZLLL2 = null;
            if (value != null && (numValueOf = Integer.valueOf(value.size())) != null) {
                int iIntValue = num.intValue();
                int iIntValue2 = numValueOf.intValue();
                boolean zBooleanValue = false;
                if (iIntValue > iIntValue2) {
                    IMGuessFacialFragment iMGuessFacialFragment2 = (IMGuessFacialFragment) aObjectS150S0100000_12.l0;
                    boolean z = true;
                    iMGuessFacialFragment2.T2 = true;
                    iMGuessFacialFragment2.aW();
                    Iterator it = ((ArrayList) ((IMGuessFacialFragment) aObjectS150S0100000_12.l0).x2).iterator();
                    while (it.hasNext()) {
                        Integer selectId = ((ChooseFeature) it.next()).getSelectId();
                        int value2 = SenseExercisePicEnum.PicOrigin.getValue();
                        if (selectId == null || selectId.intValue() != value2) {
                            z = false;
                        }
                    }
                    if (((ArrayList) ((IMGuessFacialFragment) aObjectS150S0100000_12.l0).x2).size() == 5 && z) {
                        IMGuessFacialFragment iMGuessFacialFragment3 = (IMGuessFacialFragment) aObjectS150S0100000_12.l0;
                        C533330Kp6 c533330Kp6 = iMGuessFacialFragment3.f;
                        if (c533330Kp6 != null) {
                            str = c533330Kp6.LIZIZ;
                            str2 = c533330Kp6.LIZ;
                        } else {
                            str = null;
                            str2 = null;
                        }
                        long j4 = (long) (iMGuessFacialFragment3.G2 * 1000);
                        Map<String, Integer> map = iMGuessFacialFragment3.v2;
                        C0KVA c0kva = iMGuessFacialFragment3.y2;
                        if (c0kva != null) {
                            strLIZIZ = c0kva.LIZIZ();
                        } else {
                            strLIZIZ = null;
                        }
                        C0KVA c0kva2 = ((IMGuessFacialFragment) aObjectS150S0100000_12.l0).y2;
                        if (c0kva2 != null) {
                            strLIZ = c0kva2.LIZ();
                        } else {
                            strLIZ = null;
                        }
                        C0KVA c0kva3 = ((IMGuessFacialFragment) aObjectS150S0100000_12.l0).y2;
                        if (c0kva3 != null) {
                            strLIZLLL = c0kva3.LIZLLL();
                        } else {
                            strLIZLLL = null;
                        }
                        C0KVA c0kva4 = ((IMGuessFacialFragment) aObjectS150S0100000_12.l0).y2;
                        if (c0kva4 != null) {
                            strLIZ2 = c0kva4.LIZ();
                        } else {
                            strLIZ2 = null;
                        }
                        C0KVA c0kva5 = ((IMGuessFacialFragment) aObjectS150S0100000_12.l0).y2;
                        if (c0kva5 != null) {
                            strLIZLLL2 = c0kva5.LIZLLL();
                        }
                        C0KVC c0kvc = new C0KVC(strLIZIZ, strLIZ, strLIZLLL, null, C0HNO.LIZIZ(strLIZ2, strLIZLLL2));
                        Bundle arguments = ((IMGuessFacialFragment) aObjectS150S0100000_12.l0).getArguments();
                        String str4 = "";
                        if (arguments == null || (string = arguments.getString("reflow_cid")) == null) {
                            string = "";
                        }
                        Bundle arguments2 = ((IMGuessFacialFragment) aObjectS150S0100000_12.l0).getArguments();
                        if (arguments2 != null) {
                            j = arguments2.getInt("conversation_type");
                        } else {
                            j = 0;
                        }
                        Bundle arguments3 = ((IMGuessFacialFragment) aObjectS150S0100000_12.l0).getArguments();
                        if (arguments3 != null) {
                            j2 = arguments3.getLong("conversation_short_id");
                        } else {
                            j2 = 0;
                        }
                        Bundle arguments4 = ((IMGuessFacialFragment) aObjectS150S0100000_12.l0).getArguments();
                        if (arguments4 != null) {
                            j3 = arguments4.getLong("message_id");
                        } else {
                            j3 = 0;
                        }
                        C533330Kp6 c533330Kp62 = ((IMGuessFacialFragment) aObjectS150S0100000_12.l0).f;
                        if (c533330Kp62 != null && (bool = c533330Kp62.LJIIIIZZ) != null) {
                            zBooleanValue = bool.booleanValue();
                        }
                        C0K53 c0k53 = new C0K53(str, str2, j4, map, c0kvc, j2, string, j, j3, zBooleanValue);
                        IMGuessFacialFragment iMGuessFacialFragment4 = (IMGuessFacialFragment) aObjectS150S0100000_12.l0;
                        C0KVA c0kva6 = iMGuessFacialFragment4.y2;
                        if (c0kva6 != null && (str3 = c0kva6.LJFF) != null) {
                            str4 = str3;
                        }
                        iMGuessFacialFragment4.updateProgress(90);
                        if (!iMGuessFacialFragment4.isDetached()) {
                            C693502gU.LIZ("IMGuessFacialFragment-commitAnswer", new ALambdaS141S1200000_12(iMGuessFacialFragment4, c0k53, str4, 3));
                            return;
                        }
                        return;
                    }
                    ((IMGuessFacialFragment) aObjectS150S0100000_12.l0).SV();
                    return;
                }
                if (((IMGuessFacialFragment) aObjectS150S0100000_12.l0).P2 < num.intValue()) {
                    IMGuessFacialFragment iMGuessFacialFragment5 = (IMGuessFacialFragment) aObjectS150S0100000_12.l0;
                    Intrinsics.checkNotNull(num);
                    iMGuessFacialFragment5.P2 = num.intValue();
                    IMGuessFacialFragment iMGuessFacialFragment6 = (IMGuessFacialFragment) aObjectS150S0100000_12.l0;
                    iMGuessFacialFragment6.b1 = false;
                    iMGuessFacialFragment6.TV((int) (iMGuessFacialFragment6.C3 * 101));
                    ((IMGuessFacialFragment) aObjectS150S0100000_12.l0).UV(num.intValue());
                    return;
                }
                return;
            }
            IMLog2.LIZJ(iMModuleTag, "size is null");
        }
    }
}
