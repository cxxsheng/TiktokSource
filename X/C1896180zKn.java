package X;

import com.bytedance.android.ecom.arch.slice.render.ISlcCreateViewNotify;
import com.bytedance.android.ecom.arch.slice.render.ISlcTemplateCreateListener;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.event.performance.SlcCreateViewEvent;
import java.lang.ref.WeakReference;

/* renamed from: X.0zKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1896180zKn implements ISlcTemplateCreateListener {
    public SlcTemplateViewInfo LIZ;
    public WeakReference<SlcTemplateViewInfo> LIZIZ;
    public WeakReference<ISlcCreateViewNotify> LIZJ;
    public final WeakReference<SlcRenderContext> LIZLLL;
    public final SlcCreateViewEvent LJ;
    public final SlcCreateViewInfo LJFF;

    /* JADX WARN: Removed duplicated region for block: B:125:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x021d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x023a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01a2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a4  */
    @Override // com.bytedance.android.ecom.arch.slice.render.ISlcTemplateCreateListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void notifyTemplateCreate(com.bytedance.android.ecom.arch.slice.render.SlcTemplateCreateResult r24) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1896180zKn.notifyTemplateCreate(com.bytedance.android.ecom.arch.slice.render.SlcTemplateCreateResult):void");
    }

    public C1896180zKn(WeakReference<SlcRenderContext> weakReference, SlcCreateViewEvent slcCreateViewEvent, SlcCreateViewInfo slcCreateViewInfo) {
        this.LIZLLL = weakReference;
        this.LJ = slcCreateViewEvent;
        this.LJFF = slcCreateViewInfo;
    }
}
