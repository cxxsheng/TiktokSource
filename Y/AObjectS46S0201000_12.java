package Y;

import X.C540020Kzt;
import android.os.Bundle;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes5.dex */
public class AObjectS46S0201000_12 implements Function0 {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS46S0201000_12 aObjectS46S0201000_12) {
        String string;
        C540020Kzt c540020Kzt = (C540020Kzt) aObjectS46S0201000_12.l0;
        int i = aObjectS46S0201000_12.i2;
        Bundle bundle = (Bundle) aObjectS46S0201000_12.l1;
        c540020Kzt.LJIIJ(i);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String string2 = "";
        if (bundle == null) {
            string = "";
        } else {
            string = bundle.getString("enter_from");
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        if (bundle != null) {
            string2 = bundle.getString("enter_method");
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", string2);
        eventMapBuilderNewBuilder.appendParam("postion", "photo_album");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("choose_upload_phone_method", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.HeadUploadHelper", "com.ss.android.ugc.aweme.profile.util.HeadUploadHelper", "lambda$showChooseAvatarDialog$1", "(ILandroid/os/Bundle;)Lkotlin/Unit;", "0");
        return Unit.INSTANCE;
    }

    public static final Object invoke$1(AObjectS46S0201000_12 aObjectS46S0201000_12) {
        String string;
        C540020Kzt c540020Kzt = (C540020Kzt) aObjectS46S0201000_12.l0;
        int i = aObjectS46S0201000_12.i2;
        Bundle bundle = (Bundle) aObjectS46S0201000_12.l1;
        c540020Kzt.LJIIJ(i);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String string2 = "";
        if (bundle == null) {
            string = "";
        } else {
            string = bundle.getString("enter_from");
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        if (bundle != null) {
            string2 = bundle.getString("enter_method");
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", string2);
        eventMapBuilderNewBuilder.appendParam("postion", "photo_album");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("choose_upload_phone_method", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.HeadUploadHelper", "com.ss.android.ugc.aweme.profile.util.HeadUploadHelper", "lambda$showChooseAvatarDialogOnlyForGallery$4", "(ILandroid/os/Bundle;)Lkotlin/Unit;", "0");
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS46S0201000_12 aObjectS46S0201000_12) {
        String string;
        C540020Kzt c540020Kzt = (C540020Kzt) aObjectS46S0201000_12.l0;
        int i = aObjectS46S0201000_12.i2;
        Bundle bundle = (Bundle) aObjectS46S0201000_12.l1;
        c540020Kzt.LJIIJJI(i);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String string2 = "";
        if (bundle == null) {
            string = "";
        } else {
            string = bundle.getString("enter_from");
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", string);
        if (bundle != null) {
            string2 = bundle.getString("enter_method");
        }
        eventMapBuilderNewBuilder.appendParam("enter_method", string2);
        eventMapBuilderNewBuilder.appendParam("postion", "take_picture");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("choose_upload_phone_method", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.util.HeadUploadHelper", "com.ss.android.ugc.aweme.profile.util.HeadUploadHelper", "lambda$showChooseAvatarDialog$0", "(ILandroid/os/Bundle;)Lkotlin/Unit;", "0");
        return Unit.INSTANCE;
    }

    public AObjectS46S0201000_12(int i, C540020Kzt c540020Kzt, int i2) {
        this.$t = i2;
        this.l0 = c540020Kzt;
        this.i2 = i;
        this.l1 = null;
    }

    public AObjectS46S0201000_12(int i, Bundle bundle, C540020Kzt c540020Kzt, int i2) {
        this.$t = i2;
        this.l0 = c540020Kzt;
        this.i2 = i;
        this.l1 = bundle;
    }
}
