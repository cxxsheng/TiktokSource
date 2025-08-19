package X;

import com.bytedance.jedi.arch.JediBooleanEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.tools.infini.advanceeditor.v2.scenes.EffectPanelMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xVw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1826210xVw {
    public final C693630R2o<GenericEffectCategoryModel> LIZ;
    public final String LIZIZ;
    public final EffectPanelMode LIZJ;
    public final JediBooleanEvent LIZLLL;
    public final Integer LJ;
    public final LiveDataWrapper.STATUS LJFF;

    public C1826210xVw() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1826210xVw)) {
            return false;
        }
        C1826210xVw c1826210xVw = (C1826210xVw) obj;
        return Intrinsics.areEqual(this.LIZ, c1826210xVw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1826210xVw.LIZIZ) && this.LIZJ == c1826210xVw.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1826210xVw.LIZLLL) && Intrinsics.areEqual(this.LJ, c1826210xVw.LJ) && this.LJFF == c1826210xVw.LJFF;
    }

    public final int hashCode() {
        C693630R2o<GenericEffectCategoryModel> c693630R2o = this.LIZ;
        int iHashCode = (c693630R2o == null ? 0 : c693630R2o.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode()) * 31;
        JediBooleanEvent jediBooleanEvent = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (jediBooleanEvent == null ? 0 : jediBooleanEvent.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        LiveDataWrapper.STATUS status = this.LJFF;
        return iHashCode4 + (status != null ? status.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ADVEditorEffectPanelState(launchCategory=");
        sb.append(this.LIZ);
        sb.append(", titleText=");
        sb.append(this.LIZIZ);
        sb.append(", panelMode=");
        sb.append(this.LIZJ);
        sb.append(", showState=");
        sb.append(this.LIZLLL);
        sb.append(", launchPosition=");
        sb.append(this.LJ);
        sb.append(", categoryInfoDataStatus=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1826210xVw(int i) {
        this(null, null, EffectPanelMode.ADD_EFFECT, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1826210xVw(C693630R2o<? extends GenericEffectCategoryModel> c693630R2o, String str, EffectPanelMode panelMode, JediBooleanEvent jediBooleanEvent, Integer num, LiveDataWrapper.STATUS status) {
        Intrinsics.checkNotNullParameter(panelMode, "panelMode");
        this.LIZ = c693630R2o;
        this.LIZIZ = str;
        this.LIZJ = panelMode;
        this.LIZLLL = jediBooleanEvent;
        this.LJ = num;
        this.LJFF = status;
    }

    public static C1826210xVw LIZ(C1826210xVw c1826210xVw, C693630R2o c693630R2o, EffectPanelMode effectPanelMode, JediBooleanEvent jediBooleanEvent, Integer num, LiveDataWrapper.STATUS status, int i) {
        String str;
        LiveDataWrapper.STATUS status2 = status;
        Integer num2 = num;
        JediBooleanEvent jediBooleanEvent2 = jediBooleanEvent;
        EffectPanelMode panelMode = effectPanelMode;
        C693630R2o c693630R2o2 = c693630R2o;
        if ((i & 1) != 0) {
            c693630R2o2 = c1826210xVw.LIZ;
        }
        if ((i & 2) != 0) {
            str = c1826210xVw.LIZIZ;
        } else {
            str = null;
        }
        if ((i & 4) != 0) {
            panelMode = c1826210xVw.LIZJ;
        }
        if ((i & 8) != 0) {
            jediBooleanEvent2 = c1826210xVw.LIZLLL;
        }
        if ((i & 16) != 0) {
            num2 = c1826210xVw.LJ;
        }
        if ((i & 32) != 0) {
            status2 = c1826210xVw.LJFF;
        }
        c1826210xVw.getClass();
        Intrinsics.checkNotNullParameter(panelMode, "panelMode");
        return new C1826210xVw(c693630R2o2, str, panelMode, jediBooleanEvent2, num2, status2);
    }
}
