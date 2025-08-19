package X;

import android.app.Activity;
import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.dsl.AlsDSLKt;
import com.bytedance.als.dsl.AlsVMContainer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1DtI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2274291DtI {
    /* JADX WARN: Incorrect types in method signature: <T:Lcom/bytedance/als/LogicComponent<TA;>;:LX/0QfQ;A::LX/0Ety;>(TT;)Landroid/app/Activity; */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Activity LJ(LogicComponent logicComponent) {
        Intrinsics.checkNotNullParameter(logicComponent, "<this>");
        return (Activity) ((InterfaceC680210QfQ) logicComponent).getDiContainer().LJII(null, Activity.class);
    }

    /* JADX WARN: Incorrect types in method signature: <T:Lcom/bytedance/als/LogicComponent<TA;>;:LX/0QfQ;A::LX/0Ety;>(TT;)Landroid/content/Context; */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Context LJFF(LogicComponent logicComponent) {
        Intrinsics.checkNotNullParameter(logicComponent, "<this>");
        return (Context) ((InterfaceC680210QfQ) logicComponent).getDiContainer().LJII(null, Context.class);
    }

    public static final C717470RyQ LIZJ(FragmentActivity activity, StackTraceElement[] stackTraceElementArr) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(activity);
        sb.append(" FragmentActivity findOCBuilder");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        AlsVMContainer alsVMContainer = (AlsVMContainer) C2269461DlV.LIZ(activity, AlsVMContainer.class);
        alsVMContainer.al1(activity);
        if (alsVMContainer.c == null) {
            String simpleName = Reflection.getOrCreateKotlinClass(activity.getClass()).getSimpleName();
            if (simpleName == null) {
                simpleName = "";
            }
            alsVMContainer.c = new C717470RyQ(simpleName, null, alsVMContainer.a, stackTraceElementArr);
        }
        C717470RyQ c717470RyQ = alsVMContainer.c;
        Intrinsics.checkNotNull(c717470RyQ);
        return c717470RyQ;
    }

    public static final void LIZ(AppCompatActivity appCompatActivity, Function1 init) {
        boolean z;
        Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(appCompatActivity);
        sb.append(" AppCompatActivity data{} start");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        C717470RyQ c717470RyQLIZJ = LIZJ(appCompatActivity, null);
        synchronized (c717470RyQLIZJ) {
            if (c717470RyQLIZJ.d != null) {
                z = true;
            } else {
                z = false;
            }
        }
        if (!z) {
            C716760RxH c716760RxH = c717470RyQLIZJ.c;
            C716680Rx9 c716680Rx9LIZJ = c716760RxH.LIZJ(AppCompatActivity.class, appCompatActivity, null);
            Intrinsics.checkExpressionValueIsNotNull(c716680Rx9LIZJ, "this.registerInstance(T:…ass.java, null, instance)");
            c716680Rx9LIZJ.LIZ(FragmentActivity.class);
            c716680Rx9LIZJ.LIZ(Activity.class);
            Intrinsics.checkExpressionValueIsNotNull(c716760RxH.LIZJ(Context.class, appCompatActivity, null), "this.registerInstance(T:…ass.java, null, instance)");
            Context applicationContext = appCompatActivity.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "applicationContext");
            Intrinsics.checkExpressionValueIsNotNull(c716760RxH.LIZJ(Context.class, applicationContext, "applicationContext"), "this.registerInstance(T:…ass.java, name, instance)");
            init.invoke(c716760RxH);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(appCompatActivity);
            sb2.append(" AppCompatActivity data{} start");
            C2269431DlS.LIZ(StringBuilderCache.release(sb2));
            c717470RyQLIZJ.Yk1();
            return;
        }
        throw new IllegalStateException("Can't invoke data{} because previous ObjectContainer has already created");
    }

    public static ObjectContainer LIZIZ(AbstractC2274651Dts abstractC2274651Dts, boolean z, Function1 init, int i) {
        boolean z2 = false;
        if ((i & 2) != 0) {
            z = false;
        }
        Intrinsics.checkNotNullParameter(abstractC2274651Dts, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(abstractC2274651Dts);
        sb.append(" GroupScene data{} start");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        C717470RyQ c717470RyQLIZLLL = LIZLLL(null, abstractC2274651Dts, z, null, 8);
        synchronized (c717470RyQLIZLLL) {
            if (c717470RyQLIZLLL.d != null) {
                z2 = true;
            }
        }
        if (!z2) {
            C716760RxH c716760RxH = c717470RyQLIZLLL.c;
            Intrinsics.checkExpressionValueIsNotNull(c716760RxH.LIZJ(AbstractC2274651Dts.class, abstractC2274651Dts, null), "this.registerInstance(T:…ass.java, null, instance)");
            init.invoke(c716760RxH);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(abstractC2274651Dts);
            sb2.append(" GroupScene data{} end");
            C2269431DlS.LIZ(StringBuilderCache.release(sb2));
            return c717470RyQLIZLLL.Yk1();
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(abstractC2274651Dts);
        sb3.append(" GroupScene find OCAdapterViewModel ObjectContainer created");
        String msg = StringBuilderCache.release(sb3);
        Intrinsics.checkNotNullParameter(msg, "msg");
        C2269431DlS.LIZ.e(msg);
        throw new IllegalStateException("Can't invoke data{} because previous ObjectContainer has already created");
    }

    public static C717470RyQ LIZLLL(String str, Scene scene, boolean z, ObjectContainer objectContainer, int i) {
        String name;
        C717470RyQ c717470RyQ;
        String string;
        String string2;
        String string3;
        ObjectContainer.Name name2;
        boolean z2;
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            objectContainer = null;
        }
        synchronized (C2274291DtI.class) {
            Intrinsics.checkNotNullParameter(scene, "scene");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(scene);
            sb.append(" Scene findOCBuilder");
            C2269431DlS.LIZ(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(scene);
            sb2.append(" Scene findOCBuilder checkVMContainerSceneClass: ");
            sb2.append(C2274201Dt9.LIZ);
            sb2.append(' ');
            C2269431DlS.LIZ(StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(scene);
            sb3.append(" Scene findOCBuilder resetVMContainerWhenSceneChanged: ");
            sb3.append(false);
            sb3.append(' ');
            C2269431DlS.LIZ(StringBuilderCache.release(sb3));
            AlsVMContainer alsVMContainer = (AlsVMContainer) C2269451DlU.LIZ.LIZ(scene, AlsVMContainer.class);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(scene);
            sb4.append(" Scene findOCBuilder find AlsVMContainer ");
            sb4.append(alsVMContainer);
            sb4.append(", vm owner class: ");
            Class<? extends Scene> cls = alsVMContainer.e;
            if (cls != null) {
                name = cls.getName();
            } else {
                name = null;
            }
            sb4.append(name);
            sb4.append(" instance: ");
            sb4.append((String) null);
            C2269431DlS.LIZ(StringBuilderCache.release(sb4));
            if (C2274201Dt9.LIZ) {
                alsVMContainer.Zk1(scene);
            }
            if (alsVMContainer.c == null) {
                if (objectContainer != null) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(scene);
                    sb5.append(" Scene findOCBuilder use ObjectContainer  ");
                    sb5.append(objectContainer.LIZ);
                    sb5.append(' ');
                    C2269431DlS.LIZ(StringBuilderCache.release(sb5));
                } else {
                    if (z) {
                        Scene parentScene = scene.getParentScene();
                        while (true) {
                            if (parentScene != null) {
                                if (parentScene instanceof AbstractC2274651Dts) {
                                    AbstractC2274651Dts abstractC2274651Dts = (AbstractC2274651Dts) parentScene;
                                    Intrinsics.checkNotNullParameter(abstractC2274651Dts, "<this>");
                                    if (((AlsVMContainer) C2269451DlU.LIZ.LIZ(abstractC2274651Dts, AlsVMContainer.class)).b != null) {
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append(scene);
                                        sb6.append(" Scene findOCBuilder traverseParent targetScene find  ");
                                        sb6.append(parentScene);
                                        sb6.append(' ');
                                        C2269431DlS.LIZ(StringBuilderCache.release(sb6));
                                        objectContainer = AlsDSLKt.LJIIIIZZ((AbstractC2274651Dts) parentScene);
                                        break;
                                    }
                                }
                                parentScene = parentScene.getParentScene();
                            } else {
                                StringBuilder sb7 = StringBuilderCache.get();
                                sb7.append(scene);
                                sb7.append(" Scene findOCBuilder traverseParent targetScene not found, use Activity instead} ");
                                C2269431DlS.LIZ(StringBuilderCache.release(sb7));
                                Activity activityRequireActivity = scene.requireActivity();
                                Intrinsics.checkNotNull(activityRequireActivity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                                AppCompatActivity appCompatActivity = (AppCompatActivity) activityRequireActivity;
                                Intrinsics.checkNotNullParameter(appCompatActivity, "<this>");
                                if (((AlsVMContainer) C2269461DlV.LIZ(appCompatActivity, AlsVMContainer.class)).b != null) {
                                    objectContainer = AlsDSLKt.LJII(appCompatActivity);
                                }
                            }
                        }
                        objectContainer = null;
                    } else if (scene.getParentScene() != null && (scene.getParentScene() instanceof AbstractC2274651Dts)) {
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append(scene);
                        sb8.append(" Scene findOCBuilder use parentScene directly  ");
                        Scene parentScene2 = scene.getParentScene();
                        if (parentScene2 != null) {
                            string = parentScene2.toString();
                        } else {
                            string = null;
                        }
                        sb8.append(string);
                        sb8.append(' ');
                        C2269431DlS.LIZ(StringBuilderCache.release(sb8));
                        Scene parentScene3 = scene.getParentScene();
                        Intrinsics.checkNotNull(parentScene3, "null cannot be cast to non-null type com.bytedance.scene.group.GroupScene");
                        objectContainer = AlsDSLKt.LJIIIIZZ((AbstractC2274651Dts) parentScene3);
                    } else {
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append(scene);
                        sb9.append(" Scene findOCBuilder use Activity instead} ");
                        C2269431DlS.LIZ(StringBuilderCache.release(sb9));
                        Activity activityRequireActivity2 = scene.requireActivity();
                        Intrinsics.checkNotNull(activityRequireActivity2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                        AppCompatActivity appCompatActivity2 = (AppCompatActivity) activityRequireActivity2;
                        Intrinsics.checkNotNullParameter(appCompatActivity2, "<this>");
                        if (((AlsVMContainer) C2269461DlV.LIZ(appCompatActivity2, AlsVMContainer.class)).b != null) {
                            objectContainer = AlsDSLKt.LJII(appCompatActivity2);
                        } else {
                            objectContainer = null;
                        }
                    }
                }
                Scene parentScene4 = scene.getParentScene();
                StringBuilder sb10 = StringBuilderCache.get();
                sb10.append(scene);
                sb10.append(" Scene findOCBuilder parentScene ");
                if (parentScene4 == null) {
                    string2 = null;
                } else {
                    string2 = parentScene4.toString();
                }
                sb10.append(string2);
                sb10.append(' ');
                C2269431DlS.LIZ(StringBuilderCache.release(sb10));
                if (parentScene4 instanceof AbstractC2274651Dts) {
                    StringBuilder sb11 = StringBuilderCache.get();
                    sb11.append(scene);
                    sb11.append(" Scene findOCBuilder parentScene als status ");
                    AbstractC2274651Dts abstractC2274651Dts2 = (AbstractC2274651Dts) parentScene4;
                    Intrinsics.checkNotNullParameter(abstractC2274651Dts2, "<this>");
                    if (((AlsVMContainer) C2269451DlU.LIZ.LIZ(abstractC2274651Dts2, AlsVMContainer.class)).b != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sb11.append(z2);
                    sb11.append(' ');
                    C2269431DlS.LIZ(StringBuilderCache.release(sb11));
                }
                StringBuilder sb12 = StringBuilderCache.get();
                sb12.append(scene);
                sb12.append(" Scene findOCBuilder parentObjectContainer name ");
                if (objectContainer == null || (name2 = objectContainer.LIZ) == null) {
                    string3 = null;
                } else {
                    string3 = name2.toString();
                }
                sb12.append(string3);
                sb12.append(' ');
                C2269431DlS.LIZ(StringBuilderCache.release(sb12));
                if (str == null || StringsKt__StringsKt.isBlank(str)) {
                    str = Reflection.getOrCreateKotlinClass(scene.getClass()).getSimpleName();
                }
                if (str == null) {
                    str = "";
                }
                C717470RyQ c717470RyQ2 = new C717470RyQ(str, objectContainer, alsVMContainer.a, null);
                StringBuilder sb13 = StringBuilderCache.get();
                sb13.append(scene);
                sb13.append(" Scene findOCBuilder create OCAdapterViewModel ");
                sb13.append(c717470RyQ2);
                sb13.append(" successfully");
                C2269431DlS.LIZ(StringBuilderCache.release(sb13));
                alsVMContainer.c = c717470RyQ2;
                if (C2274201Dt9.LIZ) {
                    alsVMContainer.bl1(scene);
                }
            } else {
                StringBuilder sb14 = StringBuilderCache.get();
                sb14.append(scene);
                sb14.append(" Scene findOCBuilder find previous OCAdapterViewModel ");
                sb14.append(alsVMContainer.c);
                sb14.append(" successfully");
                C2269431DlS.LIZ(StringBuilderCache.release(sb14));
            }
            c717470RyQ = alsVMContainer.c;
            Intrinsics.checkNotNull(c717470RyQ);
        }
        return c717470RyQ;
    }
}
