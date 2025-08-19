package X;

import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0w5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1771650w5w extends ViewModel implements ITopNavigationBarViewModel {
    public static final /* synthetic */ int l = 0;
    public Integer a;
    public Integer b;
    public Integer c;
    public Integer d;
    public Integer e;
    public Integer f;
    public Triple<Integer, Integer, Integer> g;
    public final MutableLiveData<Boolean> h = new MutableLiveData<>();
    public Function0<Unit> i;
    public Integer j;
    public Function1<? super View, Unit> k;

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final Integer getBtnBeautyViewId() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final Integer getBtnFlashViewId() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final Integer getBtnPublishRatioViewId() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final Integer getBtnRightViewId() {
        return this.f;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final Integer getBtnSwitchViewId() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final Integer getBtnTextViewId() {
        return this.d;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final Triple<Integer, Integer, Integer> getBtnUpperLeftTriple() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final Function1<View, Unit> getOnCameraTopRightBtnClick() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final Function0<Unit> getOnClickSettingsInPublishPage() {
        return this.i;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final LiveData<Boolean> getTopNavigationBarViewVisible() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final Integer getTopRightIcon() {
        return this.j;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final void setBtnBeautyViewId(Integer num) {
        this.b = num;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final void setBtnFlashViewId(Integer num) {
        this.a = num;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final void setBtnPublishRatioViewId(Integer num) {
        this.e = num;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final void setBtnRightViewId(Integer num) {
        this.f = num;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final void setBtnSwitchViewId(Integer num) {
        this.c = num;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final void setBtnTextViewId(Integer num) {
        this.d = num;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final void setBtnUpperLeftTriple(Triple<Integer, Integer, Integer> triple) {
        this.g = triple;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final void setOnCameraTopRightBtnClick(Function1<? super View, Unit> function1) {
        this.k = function1;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final void setOnClickSettingsInPublishPage(Function0<Unit> function0) {
        this.i = function0;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final void setTopRightIcon(Integer num) {
        this.j = num;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel
    public final void setTopBarNavigationBarViewVisible(boolean z) {
        this.h.setValue(Boolean.valueOf(z));
    }
}
