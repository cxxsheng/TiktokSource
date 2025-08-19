package X;

import android.app.Activity;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelStore;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ui_component.UiComponent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effect.EditEffectVideoModel;
import com.ss.android.ugc.aweme.effect.EffectModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.effect.EditEffectScene;
import com.ss.android.ugc.aweme.shortvideo.edit.effect.EditEffectViewModel;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.cover.MvChooseCoverBitmapCreator;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.lang.reflect.Field;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1ANe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2182551ANe extends UiComponent<EditEffectViewModel> implements InterfaceC680210QfQ {
    public final ObjectContainer g;
    public final AbstractC2274651Dts h;
    public final int i;
    public final Lazy j;
    public final Function1<Lifecycle, EditEffectViewModel> k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.g;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final AbstractC2274651Dts t0() {
        return this.h;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final Function1<Lifecycle, EditEffectViewModel> x0() {
        return this.k;
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void A0() {
        ((LiveData) ((EditEffectScene) this.j.getValue()).LLJJIJIIJIL().LJJJJLI.e.getValue()).setValue(Boolean.FALSE);
    }

    @Override // com.bytedance.ui_component.UiComponent, com.bytedance.als.LogicComponent
    public final void onDestroy() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        ParameterizedType parameterizedType;
        Type[] actualTypeArguments;
        super.onDestroy();
        try {
            Field[] declaredFields = ViewModelStore.class.getDeclaredFields();
            Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
            for (Field field : declaredFields) {
                Object obj = null;
                if (HashMap.class.isAssignableFrom(field.getType())) {
                    Type genericType = field.getGenericType();
                    if ((genericType instanceof ParameterizedType) && (parameterizedType = (ParameterizedType) genericType) != null && (actualTypeArguments = parameterizedType.getActualTypeArguments()) != null && actualTypeArguments.length != 0 && actualTypeArguments.length == 2) {
                        Type type = actualTypeArguments[0];
                        Type type2 = actualTypeArguments[1];
                        if (Intrinsics.areEqual(type, String.class) && Intrinsics.areEqual(type2, ViewModel.class)) {
                            field.setAccessible(true);
                            Activity activityLJ = C2274291DtI.LJ(this);
                            Intrinsics.checkNotNull(activityLJ, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                            Object obj2 = field.get(((FragmentActivity) activityLJ).getViewModelStore());
                            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, *>");
                            HashMap map = (HashMap) obj2;
                            Set setKeySet = map.keySet();
                            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
                            Iterator it = setKeySet.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                Object next = it.next();
                                String str = (String) next;
                                Intrinsics.checkNotNull(str);
                                String canonicalName = EditEffectVideoModel.class.getCanonicalName();
                                Intrinsics.checkNotNullExpressionValue(canonicalName, "getCanonicalName(...)");
                                if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) canonicalName, false, 2, (Object) null)) {
                                    obj = next;
                                    break;
                                }
                            }
                            String str2 = (String) obj;
                            if (str2 != null) {
                                map.remove(str2);
                                return;
                            }
                            return;
                        }
                    }
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.ef.edi46", "for2remedefvimod", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ui_component.UiComponent
    public final void B0() {
        boolean zNL0;
        C1827920xYh c1827920xYh;
        this.j.getValue();
        EditEffectScene editEffectScene = (EditEffectScene) this.j.getValue();
        InterfaceC734140SkD interfaceC734140SkD = (InterfaceC734140SkD) editEffectScene.f.getValue();
        if (interfaceC734140SkD != null) {
            zNL0 = interfaceC734140SkD.nL0();
        } else {
            zNL0 = false;
        }
        boolean z = true;
        boolean z2 = !zNL0;
        final C2182511ANa c2182511ANaLLJJIJIIJIL = editEffectScene.LLJJIJIIJIL();
        boolean zShareToDailySupportStreamEdit = ((VideoPublishEditModel) editEffectScene.h.getValue(editEffectScene, EditEffectScene.j[0])).shareToDailySupportStreamEdit();
        ((LiveData) c2182511ANaLLJJIJIIJIL.LJJJJLI.e.getValue()).setValue(Boolean.TRUE);
        EditEffectVideoModel editEffectVideoModel = c2182511ANaLLJJIJIIJIL.LJJJJLI;
        editEffectVideoModel.c = z2;
        editEffectVideoModel.b = zShareToDailySupportStreamEdit;
        Fragment fragment = c2182511ANaLLJJIJIIJIL.LJJIJIIJI.c;
        if (fragment != null && (fragment instanceof C1AI1) && (c1827920xYh = ((C1AI1) fragment).h) != null) {
            ((EffectModel) ((ArrayList) c1827920xYh.a).get(1)).isEnabled = z2;
            c1827920xYh.notifyItemChanged(1);
        }
        if (c2182511ANaLLJJIJIIJIL.LIZ.isMultiVideoEdit() && (c2182511ANaLLJJIJIIJIL.LJJIJIIJI.c instanceof C1AI1)) {
            c2182511ANaLLJJIJIIJIL.LJIIL();
        }
        if (c2182511ANaLLJJIJIIJIL.LIZ.isBirthdayBlessMv()) {
            String str = c2182511ANaLLJJIJIIJIL.LIZ.mvCreateVideoData.mvId;
            if (!TextUtils.isEmpty(c2182511ANaLLJJIJIIJIL.LJJJZ) && !TextUtils.equals(c2182511ANaLLJJIJIIJIL.LJJJZ, str) && c2182511ANaLLJJIJIIJIL.LIZ.isMvThemeVideoType()) {
                final int frameHeight = c2182511ANaLLJJIJIIJIL.LJIJJLI.getFrameHeight();
                final int frameWidth = c2182511ANaLLJJIJIIJIL.LJIJJLI.getFrameWidth();
                if (frameWidth != 0 && frameHeight != 0) {
                    int iCeil = (int) Math.ceil((UIUtils.getScreenWidth(c2182511ANaLLJJIJIIJIL.LJJIJIL) - (Math.round(UIUtils.dip2Px(c2182511ANaLLJJIJIIJIL.LJJIJIL, 24.0f)) * 2)) / (frameWidth * 1.0f));
                    MvChooseCoverBitmapCreator mvChooseCoverBitmapCreator = new MvChooseCoverBitmapCreator();
                    mvChooseCoverBitmapCreator.setFirstFrameVisibleLiveData(new MutableLiveData<>());
                    mvChooseCoverBitmapCreator.setFirstFrameBitmapLiveData(new MutableLiveData<>());
                    mvChooseCoverBitmapCreator.setImgSize(frameWidth, frameHeight);
                    mvChooseCoverBitmapCreator.getBitmapList(c2182511ANaLLJJIJIIJIL.LJJIJIL, c2182511ANaLLJJIJIIJIL.LJJIFFI, iCeil, new InterfaceC1234480i7X() { // from class: X.1ANO
                        @Override // X.InterfaceC1234480i7X
                        public final void LIZIZ(List list) {
                            C2182511ANa c2182511ANa = c2182511ANaLLJJIJIIJIL;
                            int i = frameWidth;
                            int i2 = frameHeight;
                            c2182511ANa.getClass();
                            C05ML c05ml = new C05ML(i, i2);
                            c05ml.LLLLIL(list);
                            c2182511ANa.LJIJJLI.setAdapter(c05ml);
                        }
                    });
                }
            }
            c2182511ANaLLJJIJIIJIL.LJJJZ = str;
        }
        InterfaceC730710Seg interfaceC730710Seg = c2182511ANaLLJJIJIIJIL.LJJIJLIJ;
        if (interfaceC730710Seg != null && interfaceC730710Seg.ce() != null && c2182511ANaLLJJIJIIJIL.LJJIJLIJ.ce().getValue() != null) {
            HashSet hashSet = new HashSet();
            hashSet.add(3);
            hashSet.add(17);
            c2182511ANaLLJJIJIIJIL.LJJJJLI.d = !c2182511ANaLLJJIJIIJIL.LJJIJLIJ.ce().getValue().invoke().LJJJJ(hashSet).isEmpty();
        } else {
            InterfaceC730710Seg interfaceC730710Seg2 = c2182511ANaLLJJIJIIJIL.LJJIJLIJ;
            if (interfaceC730710Seg2 == null || !interfaceC730710Seg2.Ua()) {
                z = false;
            }
            c2182511ANaLLJJIJIIJIL.LJJJJLI.d = z;
        }
        c2182511ANaLLJJIJIIJIL.LIZJ(false);
    }

    public C2182551ANe(ObjectContainer diContainer, EditRootScene parentScene) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        this.g = diContainer;
        this.h = parentScene;
        this.i = R.id.ojy;
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 977));
        this.k = AFLambdaS405S0000000_46.get$arr$(271);
    }
}
