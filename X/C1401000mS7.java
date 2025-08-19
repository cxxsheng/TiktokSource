package X;

import android.content.Context;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashSet;
import java.util.concurrent.ExecutorService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0mS7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401000mS7 extends BaseControllerListener<ImageInfo> {
    public long LIZ;
    public boolean LIZIZ;
    public final /* synthetic */ SmartImageView LIZJ;
    public final /* synthetic */ Ref.ObjectRef<Uri> LIZLLL;
    public final /* synthetic */ int LJ;
    public final /* synthetic */ boolean LJFF;
    public final /* synthetic */ String LJI;
    public final /* synthetic */ String LJII;
    public final /* synthetic */ String LJIIIIZZ;
    public final /* synthetic */ Function0<InterfaceC1400690mRc> LJIIIZ;
    public final /* synthetic */ Function2<Drawable, ImageInfo, Unit> LJIIJ;
    public final /* synthetic */ Function1<Throwable, Unit> LJIIJJI;

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onSubmit(String str, Object obj) {
        super.onSubmit(str, obj);
        this.LIZ = System.nanoTime();
        ExecutorService iOExecutor = ThreadPoolHelper.getIOExecutor();
        final SmartImageView smartImageView = this.LIZJ;
        final Ref.ObjectRef<Uri> objectRef = this.LIZLLL;
        iOExecutor.execute(new Runnable() { // from class: X.0mS8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Context context;
                C1401000mS7 c1401000mS7 = this.a;
                LinkedHashSet<String> linkedHashSet = C1668330tPI.LIZ;
                SmartImageView smartImageView2 = smartImageView;
                if (smartImageView2 != null) {
                    context = smartImageView2.getContext();
                } else {
                    context = null;
                }
                c1401000mS7.LIZIZ = C1668330tPI.LIZ(context, objectRef.element);
            }
        });
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        InterfaceC1400690mRc interfaceC1400690mRcInvoke;
        super.onFailure(str, th);
        Function1<Throwable, Unit> function1 = this.LJIIJJI;
        if (function1 != null) {
            function1.invoke(th);
        }
        long j = this.LIZ;
        Uri uri = this.LIZLLL.element;
        boolean z = this.LIZIZ;
        int i = this.LJ;
        boolean z2 = this.LJFF;
        String str2 = this.LJI;
        String str3 = this.LJII;
        String str4 = this.LJIIIIZZ;
        Function0<InterfaceC1400690mRc> function0 = this.LJIIIZ;
        if (function0 != null) {
            interfaceC1400690mRcInvoke = function0.invoke();
        } else {
            interfaceC1400690mRcInvoke = null;
        }
        C1400980mS5.LJ(j, uri, z, i, z2, str2, th, str3, str4, interfaceC1400690mRcInvoke);
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        InterfaceC1400690mRc interfaceC1400690mRcInvoke;
        Drawable topLevelDrawable;
        Function2<Drawable, ImageInfo, Unit> function2;
        super.onFinalImageSet(str, obj, animatable);
        long j = this.LIZ;
        Uri uri = this.LIZLLL.element;
        boolean z = this.LIZIZ;
        int i = this.LJ;
        boolean z2 = this.LJFF;
        String str2 = this.LJI;
        String str3 = this.LJII;
        String str4 = this.LJIIIIZZ;
        Function0<InterfaceC1400690mRc> function0 = this.LJIIIZ;
        if (function0 != null) {
            interfaceC1400690mRcInvoke = function0.invoke();
        } else {
            interfaceC1400690mRcInvoke = null;
        }
        C1400980mS5.LJ(j, uri, z, i, z2, str2, null, str3, str4, interfaceC1400690mRcInvoke);
        C1403690mWS.LIZ("state_image_load_complete");
        SmartImageView smartImageView = this.LIZJ;
        if (smartImageView != null && (topLevelDrawable = smartImageView.getTopLevelDrawable()) != null && (function2 = this.LJIIJ) != null) {
            function2.invoke(topLevelDrawable, obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1401000mS7(SmartImageView smartImageView, Ref.ObjectRef<Uri> objectRef, int i, boolean z, String str, String str2, String str3, Function0<? extends InterfaceC1400690mRc> function0, Function2<? super Drawable, ? super ImageInfo, Unit> function2, Function1<? super Throwable, Unit> function1) {
        this.LIZJ = smartImageView;
        this.LIZLLL = objectRef;
        this.LJ = i;
        this.LJFF = z;
        this.LJI = str;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = function0;
        this.LJIIJ = function2;
        this.LJIIJJI = function1;
    }
}
