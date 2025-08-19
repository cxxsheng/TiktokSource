package X;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.external.ui.EditConfig;
import com.ss.android.ugc.aweme.services.external.ui.ShareConfig;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.LowQualityModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.net.EffectListResponse;
import com.ss.ugc.aweme.creative.RapidRedPacketModel;
import java.util.LinkedHashMap;
import java.util.List;

/* renamed from: X.0RPy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public interface InterfaceC699710RPy {
    AbstractC687310Qqs LIZ(ObjectContainer objectContainer);

    boolean LIZIZ(BaseShortVideoContext baseShortVideoContext);

    InterfaceC682220Qif LIZJ(Scene scene);

    void LIZLLL(ShortVideoContext shortVideoContext, Intent intent, int i);

    void LJ(ShortVideoContext shortVideoContext, EditConfig editConfig);

    boolean LJFF(ShortVideoContext shortVideoContext);

    boolean LJI(String str, boolean z);

    boolean LJII(ShortVideoContext shortVideoContext, Effect effect);

    boolean LJIIIIZZ(ShortVideoContext shortVideoContext);

    boolean LJIIIZ(ShortVideoContext shortVideoContext);

    void LJIIJ(Activity activity, View view, VideoPublishEditModel videoPublishEditModel);

    void LJIIJJI(VideoPublishEditModel videoPublishEditModel, LinkedHashMap<String, String> linkedHashMap);

    void LJIIL(ObjectContainer objectContainer, C0RP8 c0rp8);

    void LJIILIIL(EditReportModel editReportModel, RapidRedPacketModel rapidRedPacketModel, InterfaceC701430RWo interfaceC701430RWo, LowQualityModel lowQualityModel, String str, int i, LinkedHashMap<String, String> linkedHashMap);

    C0RGA LJIILJJIL(FragmentActivity fragmentActivity);

    String LJIILL(ShortVideoContext shortVideoContext, String str);

    C0G87 LJIILLIIL(ObjectContainer objectContainer, AppCompatActivity appCompatActivity, C0G77 c0g77, InterfaceC1357870lKY interfaceC1357870lKY, C0GDR c0gdr, List<? extends EffectCategoryModel> list);

    void LJIIZILJ(FragmentActivity fragmentActivity, EventMapBuilder eventMapBuilder, ShortVideoContext shortVideoContext);

    String LJIJ(int i);

    boolean LJIJI(Effect effect);

    boolean LJIJJ(ShortVideoContext shortVideoContext);

    boolean LJIJJLI(ShortVideoContext shortVideoContext);

    void LJIL(ShortVideoContext shortVideoContext);

    boolean LJJ();

    void LJJI(EditConfig editConfig, ShareConfig shareConfig);

    boolean LJJIFFI(ShortVideoContext shortVideoContext);

    void LJJII(AppCompatActivity appCompatActivity, ShortVideoContext shortVideoContext, Effect effect, C0RHL c0rhl, C0RQJ c0rqj, boolean z, Bundle bundle, EffectListResponse effectListResponse, ObjectContainer objectContainer);
}
